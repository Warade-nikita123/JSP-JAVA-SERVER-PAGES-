package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.OrderDAO;
import com.dao.OrderDAOImpl;
import com.model.Order;

@WebServlet("/UpdateFormServlet")
public class UpdateFormServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public UpdateFormServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		int id = Integer.parseInt(request.getParameter("oid"));

		OrderDAO dao = new OrderDAOImpl();  

		Order order = dao.findOrderById(id);

		out.print("<form action='UpdateServlet' method='get'>");

		out.print("<input type='text' name='oid' value='" + order.getOrder_id()  + "'>");
		out.print("<input type='text' name='cname' value='" +order.getCustomer_name()+ "'>");
		out.print("<input type='text' name='pname' value='" + order.getProduct_name() + "'>");
		out.print("<input type='text' name='quantity' value='" + order.getQuantity() + "'>");

		out.print("<input type='submit' value='UPDATE'>");
		out.print("</form>");

	}


}
