package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.EmlpoyeeDAO;
import com.dao.EmployeeDAOImpl;

@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public DeleteServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		int id = Integer.parseInt(request.getParameter("id"));

		EmlpoyeeDAO dao = new EmployeeDAOImpl();

		int count = dao.deleteEmployee(id);

		if (count > 0) {
			out.print("<h1> EMPLOYEE DELETE </h1>");
			RequestDispatcher rd = request.getRequestDispatcher("display.jsp");
			rd.include(request, response);

		}
		else
			out.print("<h1> FAIL </h1>");

	}

}