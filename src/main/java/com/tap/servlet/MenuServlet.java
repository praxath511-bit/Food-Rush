package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.dio.impl.Menu_Impi;
import com.tapModel.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Menu")
public class MenuServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		
		int rid = Integer.parseInt( req.getParameter("restaurantId"));
		
		
		Menu_Impi menu_Impi = new Menu_Impi();
		
		List<Menu> menuList = menu_Impi.getMenuByRestaurnt(rid);
		

	
		req.setAttribute("menus", menuList);
		RequestDispatcher rd = req.getRequestDispatcher("Menu.jsp");
		rd.forward(req, resp);
}

}
