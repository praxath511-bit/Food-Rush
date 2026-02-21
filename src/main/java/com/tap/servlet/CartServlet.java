package com.tap.servlet;



import java.io.IOException;

import com.tap.dio.impl.Menu_Impi;
import com.tapModel.Cart;
import com.tapModel.CartItem;
import com.tapModel.Menu;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException
    {
    	
    	HttpSession session = req.getSession();
    	
   	Cart cart =(Cart) session.getAttribute("cart");
    	
   int newRestaurantId = Integer.parseInt(	req.getParameter("restaurantId"));
   Integer oldRestauranId=(Integer)	session.getAttribute("oldRestauranId");
    	
    	if(cart==null ||oldRestauranId !=newRestaurantId) {
    		cart =new Cart();
    		
    		session.setAttribute("cart",cart);
    		session.setAttribute("oldRestauranId", newRestaurantId);
    	}
    	
    	
    	
    	String action= req.getParameter("action");
    	
    	if(action.equals("add")) {
    		addItem(req,cart);
    	}
    	else if(action.equals("update")) {
    		updateItem(req,cart);
    	}
    	else if(action.equals("remove")) {
    		removeItem(req,cart);
    	}
    	
    	resp.sendRedirect("Cart.jsp");
    }
        
    private void addItem(HttpServletRequest req, Cart cart) {

        int menuId = Integer.parseInt(req.getParameter("menuId"));
        int quantity = Integer.parseInt(req.getParameter("quantity"));
        
        Menu_Impi dao = new Menu_Impi();
         Menu menu = dao.getMenu(menuId);
        
     
        String itemName = menu.getItemName();
        int price = menu.getPrice();
        
        CartItem item = new CartItem (menuId, price, itemName, quantity);
        cart.addCartItem(item);
    }

    private void updateItem(HttpServletRequest req, Cart cart) {

        int itemId = Integer.parseInt(req.getParameter("itemId"));
        int quantity = Integer.parseInt(req.getParameter("quantity"));

        cart.updateCartItem(itemId, quantity);
    }
 
    private void removeItem(HttpServletRequest req, Cart cart) {

        int itemId = Integer.parseInt(req.getParameter("itemId"));
        cart.removeCartItem(itemId);
    }
}
