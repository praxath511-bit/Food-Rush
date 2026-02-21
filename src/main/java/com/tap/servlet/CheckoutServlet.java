package com.tap.servlet;

import java.io.IOException;

import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;

import com.tap.dio.impl.OrderImpl;
import com.tap.dio.impl.OrderItemImpi;
import com.tapModel.Cart;
import com.tapModel.CartItem;
import com.tapModel.Order;
import com.tapModel.OrderItem;
import com.tapModel.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/placeOrder")
public class CheckoutServlet extends HttpServlet {
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		
		
		HttpSession session = req.getSession();
		Cart cart =(Cart)session.getAttribute("cart");
		int restaurantId=(int)session.getAttribute("oldRestauranId");
		User user=(User)session.getAttribute("user");
		if(user==null) {
			RequestDispatcher rd = req.getRequestDispatcher("login.jsp");
			rd.forward(req, resp);
		}
		
		if(cart !=null && !cart.getItems().isEmpty()) {
		
		String address=req.getParameter("address");
		String paymentMethod=req.getParameter("paymentMethod");
		
	    Order order = new Order();
	   order.setUserId(user.getUserId());
	   order.setRestaurantId(restaurantId);
	   order.setOrderDate(new Timestamp(System.currentTimeMillis()));
	   order.setAddress(address);
	   order.setPaymentMethed(paymentMethod);
	   order.setStatus("Pending");
	    
	   int totalAmount=0;
	   for(CartItem cartItem:cart.getItems().values()) {
		    int totalPrice= cartItem.getPrice() * cartItem.getQuantity();
		    totalAmount += totalPrice;  
	   }
	   
	   order.setTotalAmount(totalAmount);
	
	   
	OrderImpl orderImpl = new OrderImpl();
	   int orderId = orderImpl.addOrder(order);
	   
	   OrderItem orderItem = new OrderItem();
	   
	   for(CartItem item:cart.getItems().values()) {
		   int itemId = item.getItemId(); 
		   int quantity = item.getQuantity();
		   int totalPrice = item.getTotalPrice();
		   
		   orderItem.setOrerId(orderId);
		   orderItem.setMenuId(itemId);
		   orderItem.setQuantity(quantity);
		   orderItem.setTotalPrice(totalPrice);
	   	}
	  OrderItemImpi orderItemImpi = new OrderItemImpi();
	  
	  
	  orderItemImpi.addOrderItem(orderItem);
	  		
	  session.removeAttribute("cart");
	  resp.sendRedirect("Conform.jsp");
		}
		else {
			resp.sendRedirect("Cart.jsp");
		}
		
		
	}
}
