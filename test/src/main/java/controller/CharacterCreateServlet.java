package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.CharacterDAO;
import model.Character;
import service.CharacterGenerator;
@WebServlet("/CharacterCreateServlet")
public class CharacterCreateServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		request.getRequestDispatcher("/WEB-INF/view/CharacterCreate.jsp")
				.forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request,
	        HttpServletResponse response)
	        throws ServletException, IOException {
		System.out.println("===== Character Creation =====");

		String name = request.getParameter("characterName");
		String gender = request.getParameter("gender");

		System.out.println("Name = " + name);
		System.out.println("Gender = " + gender);

		HttpSession session = request.getSession();

		Integer accountId = (Integer) session.getAttribute("accountId");

		System.out.println("Account ID = " + accountId);
	    CharacterGenerator generator = new CharacterGenerator();

	    Character character =
	            generator.generate(accountId, name, gender);
	    System.out.println("Race ID = " + character.getRaceId());
	    System.out.println("Realm ID = " + character.getRealmId());
	    System.out.println("Dao Heart ID = " + character.getDaoHeartId());
	    System.out.println("Bloodline ID = " + character.getBloodlineId());
	    CharacterDAO dao = new CharacterDAO();

	    dao.insert(character);

	    session.setAttribute("character", character);

	    response.sendRedirect("GameServlet");
	}
}
