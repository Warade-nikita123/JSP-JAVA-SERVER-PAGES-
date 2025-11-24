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

@WebServlet("/ReadServlet")
public class ReadServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public ReadServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		EmlpoyeeDAO dao = new EmployeeDAOImpl();
		List<Employee> employeeList = dao.getAllEmployees();

		out.print("<head>");
		out.print("<link rel='stylesheet' href='css/table.css'>");
		out.print("</head>");
		Iterator<Employee> itr = employeeList.iterator();

		out.print("<table border='1px solid black'>");
		out.print("<tr>");
		out.print("<th> ID </th>");
		out.print("<th> NAME </th>");
		out.print("<th> SALARY </th>");
		out.print("<th> DEPARTMENT </th>");
		out.print("<th> DELETE </th>");
		out.print("<th> UPDATE </th>");
		out.print("</tr>");

		while (itr.hasNext()) {

			Employee employee = itr.next();
			out.print("<tr>");
			out.print("<td>" + employee.getEmpid() + "</td>");
			out.print("<td>" + employee.getEname() + "</td>");
			out.print("<td>" + employee.getSalary() + "</td>");
			out.print("<td>" + employee.getDept() + "</td>");
		
			out.print("<td>");
			out.print("<a href='DeleteServlet?id="+employee.getEmpid()+"'>"+"DELETE"+"</a>");
			out.print("</td>");
			out.print("<td>");
			out.print("<a href='UpdateFormServlet?id="+employee.getEmpid()+"'>"+"UPDATE"+"</a>");
			out.print("</td>");
			
			
			out.print("</tr>");

		}

		out.print("</table>");

	}

}