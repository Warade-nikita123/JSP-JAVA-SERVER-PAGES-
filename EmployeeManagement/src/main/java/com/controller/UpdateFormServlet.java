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

import com.dao.EmlpoyeeDAO;
import com.dao.EmployeeDAOImpl;
import com.model.Employee;

@WebServlet("/UpdateFormServlet")
public class UpdateFormServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public UpdateFormServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		int id = Integer.parseInt(request.getParameter("id"));

		EmlpoyeeDAO dao = new EmployeeDAOImpl();  

		Employee employee = dao.findEmployeeById(id);

		out.print("<form action='UpdateServlet' method='get'>");

		out.print("<input type='text' name='id' value='" + employee.getEmpid() + "'>");
		out.print("<input type='text' name='name' value='" +employee.getEname() + "'>");
		out.print("<input type='text' name='salary' value='" + employee.getSalary() + "'>");
		out.print("<input type='text' name='dept' value='" + employee.getDept() + "'>");

		out.print("<input type='submit' value='UPDATE'>");
		out.print("</form>");


	}

}