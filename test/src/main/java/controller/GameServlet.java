package controller;

import java.io.IOException;

import dao.CharacterDAO;
import dao.RealmDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Character;
import model.Monster;
import model.Realm;
import service.CharacterStatus;
import service.CharacterStatusService;

@WebServlet("/GameServlet")
public class GameServlet extends HttpServlet {

    private CharacterStatusService characterStatusService = new CharacterStatusService();
    private CharacterDAO characterDAO = new CharacterDAO();
    private RealmDAO realmDAO = new RealmDAO();

    private static final int MEDITATION_EXP = 10;
    private static final int ATTACK_DAMAGE = 10;
    private static final String MONSTER_NAME = "Wild Golem";
    private static final int MONSTER_MAX_HP = 50;

    // Threshold keyed by realm order_number (1 = Mortal 1, 2 = Mortal 2, etc.)
    private static final java.util.Map<Integer, Long> REALM_THRESHOLDS =
        java.util.Map.of(1, 100L, 2, 300L, 3, 700L);

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("accountId") == null) {

            response.sendRedirect("LoginServlet");
            return;
        }

        int accountId = (Integer) session.getAttribute("accountId");

        CharacterStatus status = characterStatusService.loadCharacterStatus(accountId);

        if (status == null) {

            response.sendRedirect("CharacterCreateServlet");
            return;
        }

        request.setAttribute("characterStatus", status);

        // Flash message: read once from session, then clear
        String flashMessage = (String) session.getAttribute("flashMessage");
        if (flashMessage != null) {
            request.setAttribute("message", flashMessage);
            session.removeAttribute("flashMessage");
        }

        // Forward monster from session (may be null on first visit)
        Monster sessionMonster = (Monster) session.getAttribute("monster");
        request.setAttribute("monster", sessionMonster);

        request.getRequestDispatcher("/WEB-INF/view/Game.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("accountId") == null) {
            response.sendRedirect("LoginServlet");
            return;
        }

        int accountId = (Integer) session.getAttribute("accountId");
        String action = request.getParameter("action");

        Character character = characterDAO.findByAccountId(accountId);
        if (character == null) {
            response.sendRedirect("CharacterCreateServlet");
            return;
        }

        String message = null;

        if ("meditate".equals(action)) {

            long newExp = character.getCultivationExp() + MEDITATION_EXP;
            character.setCultivationExp(newExp);

            // Check realm progression using order_number
            Realm currentRealm = realmDAO.findById(character.getRealmId());
            int order = currentRealm != null ? currentRealm.getOrderNumber() : 1;
            Long thresholdObj = REALM_THRESHOLDS.get(order);
            long threshold = thresholdObj != null ? thresholdObj : Long.MAX_VALUE;

            if (newExp >= threshold) {
                // Advance: look up next realm from DB by order_number
                Realm nextRealm = realmDAO.findNextRealm(order);
                if (nextRealm != null) {
                    character.setRealmId(nextRealm.getRealmId());
                    character.setCultivationExp(newExp - threshold);
                    message = "Breakthrough! You have advanced to " + nextRealm.getRealmName() + "!";
                } else {
                    // Already at max realm — keep exp but no advancement
                    message = "You have reached the peak of cultivation. +" + MEDITATION_EXP + " exp.";
                }
            } else {
                message = "You meditate and gain " + MEDITATION_EXP + " cultivation exp.";
            }

            characterDAO.updateCultivation(character.getCharacterId(),
                character.getCultivationExp(), character.getRealmId());
        }

        // COMBAT ACTIONS

        // Get or create monster in session
        Monster monster = (Monster) session.getAttribute("monster");
        if (monster == null) {
            monster = new Monster(MONSTER_NAME, MONSTER_MAX_HP);
            session.setAttribute("monster", monster);
        }

        if ("start_combat".equals(action)) {
            monster.reset();
            message = "A wild " + monster.getName() + " appears!";
        }

        if ("attack".equals(action)) {
            if (monster.isAlive()) {
                int beforeHp = monster.getCurrentHp();
                monster.setCurrentHp(beforeHp - ATTACK_DAMAGE);
                int dealt = Math.min(ATTACK_DAMAGE, beforeHp);
                if (!monster.isAlive()) {
                    message = "You defeated the " + monster.getName() + "! Victory!";
                } else {
                    message = "You deal " + dealt + " damage to the " + monster.getName()
                        + ". (" + monster.getCurrentHp() + "/" + monster.getMaxHp() + " HP)";
                }
            } else {
                message = "The " + monster.getName() + " is already defeated.";
            }
        }

        // Store message in session for display after redirect (flash)
        session.setAttribute("flashMessage", message);

        response.sendRedirect("GameServlet");
    }
}