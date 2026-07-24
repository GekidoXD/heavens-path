package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.AccountDAO;
import model.Account;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/view/Register.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        Account account = new Account();

        account.setUsername(username);
        account.setEmail(email);
        account.setPasswordHash(password);   // We'll replace this with BCrypt later.

        AccountDAO dao = new AccountDAO();

        boolean success = dao.register(account);

        if (success) {

            response.sendRedirect("LoginServlet");

        } else {

            request.setAttribute("error",
                    "Registration failed.");

            request.getRequestDispatcher("/WEB-INF/view/Register.jsp")
                   .forward(request, response);

        }

    }

}