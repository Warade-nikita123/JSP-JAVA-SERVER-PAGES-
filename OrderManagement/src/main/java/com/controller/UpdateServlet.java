package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.OrderDAO;
import com.dao.OrderDAOImpl;
import com.model.Order;


@WebServlet("/UpdateServlet")
public class UpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
    public UpdateServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		int oid=Integer.parseInt(request.getParameter("oid"));
		String cname=request.getParameter("cname");
		String pname=request.getParameter("pname");
		 int quantity=Integer.parseInt(request.getParameter("quantity"));
		 
		 Order order=new Order(oid,cname,pname,quantity);
		
		OrderDAO dao=new OrderDAOImpl();
		
		int count=dao.updateOrder(order);
		
		if(count>0) {
			out.print("<h1>SUCCESS</h1>");
			RequestDispatcher rd=request.getRequestDispatcher("display.jsp");
			rd.include(request, response);
			
		}
		else {
			out.print("<h1>FAIL</h1>");
	}

}
}
