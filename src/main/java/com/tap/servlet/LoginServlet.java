package com.tap.servlet;

import java.io.IOException;

import com.tap.dio.impl.UserDAOImpl;
import com.tapModel.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        UserDAOImpl dao = new UserDAOImpl();
        User user = dao.login(email,password);

        if(user != null){

            HttpSession session = req.getSession();
            session.setAttribute("user", user);
            session.setAttribute("username", user.getName()); // for display

            resp.sendRedirect("Home");

        } else {
            req.setAttribute("msg","Invalid Credentials");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }

    }
}
