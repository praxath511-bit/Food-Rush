package com.tap.servlet;

import java.io.IOException;
import java.sql.Timestamp;

import com.tap.dio.impl.UserDAOImpl;
import com.tapModel.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setAddress(req.getParameter("address"));
        user.setPhoneNo(req.getParameter("phone"));
        user.setCreatedDate(new Timestamp(System.currentTimeMillis()));
        user.setLastLoginDate(new Timestamp(System.currentTimeMillis()));

        UserDAOImpl dao = new UserDAOImpl ();

        boolean result = dao.addUser(user);

        if(result){

            HttpSession session = req.getSession();
            session.setAttribute("username", user.getName());
            session.setAttribute("userId", user.getUserId()); // optional

            resp.sendRedirect("Home");

        } else {
            req.setAttribute("msg","Registration Failed");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
        }

    }
}
