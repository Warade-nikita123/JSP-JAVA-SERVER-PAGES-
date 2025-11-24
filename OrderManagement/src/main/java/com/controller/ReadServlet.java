package com.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.OrderDAO;
import com.dao.OrderDAOImpl;
import com.model.Order;

@WebServlet("/ReadServlet")
public class ReadServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public ReadServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		OrderDAO dao = new OrderDAOImpl();
		List<Order> orderList = dao.getAllOrders();

		out.print("<head>");
		out.print("<link rel='stylesheet' href='css/table.css'>");
		out.print("</head>");
		Iterator<Order> itr = orderList.iterator();

		out.print("<table border='1px solid black'>");
		out.print("<tr>");
		out.print("<th> ID </th>");
		out.print("<th> CUSTOMER_NAME </th>");
		out.print("<th> PRODUCT_NAME </th>");
		out.print("<th> QUANTITY </th>");
		out.print("<th> DELETE </th>");
		out.print("<th> UPDATE </th>");
		out.print("</tr>");

		while (itr.hasNext()) {

			Order order = itr.next();
			out.print("<tr>");
			out.print("<td>" + order.getOrder_id() + "</td>");
			out.print("<td>" +order.getCustomer_name() + "</td>");
			out.print("<td>" + order.getProduct_name() + "</td>");
			out.print("<td>" + order.getQuantity() + "</td>");
			
			out.print("<td>");
			out.print("<a href='DeleteServlet?oid="+order.getOrder_id()+"'>"+"DELETE"+"</a>");
			out.print("</td>");
			out.print("<td>");
			out.print("<a href='UpdateFormServlet?oid="+order.getOrder_id()+"'>"+"UPDATE"+"</a>");
			out.print("</td>");
			
			
			out.print("</tr>");

		}

		out.print("</table>");

	}
	
	
}
