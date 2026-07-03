package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.AccountDAO;
import dao.CharacterDAO;
import model.Account;
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/view/Login.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        AccountDAO dao = new AccountDAO();

        Account account = dao.login(username, password);

        if (account != null) {

            HttpSession session = request.getSession();

            session.setAttribute("account", account);
            session.setAttribute("accountId", account.getAccountId());
            CharacterDAO characterDAO = new CharacterDAO();

            model.Character character = characterDAO.findByAccountId(account.getAccountId());

            if (character == null) {

                response.sendRedirect("CharacterCreateServlet");

            } else {

                session.setAttribute("character", character);

                response.sendRedirect("GameServlet");

            }

        } else {

            request.setAttribute("error", "Invalid username or password.");

            request.getRequestDispatcher("/WEB-INF/view/Login.jsp")
                   .forward(request, response);
        }
    }
}