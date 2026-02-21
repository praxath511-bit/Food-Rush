package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.dio.impl.RestaurantImplimation;
import com.tapModel.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Home")
public class Homeservlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        RestaurantImplimation dao = new RestaurantImplimation();
        List<Restaurant> allRestaurant = dao.getAllRestaurant();


        req.setAttribute("restaurants", allRestaurant);

        RequestDispatcher rd = req.getRequestDispatcher("/Home.jsp"); // leading slash

        rd.forward(req, resp);
    }
}
