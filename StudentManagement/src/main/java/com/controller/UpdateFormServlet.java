package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.StudentDAO;
import com.dao.StudentDAOImpl;
import com.model.Student;

@WebServlet("/UpdateFormServlet")
public class UpdateFormServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public UpdateFormServlet() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		int id = Integer.parseInt(request.getParameter("id"));

		StudentDAOImpl dao = new StudentDAOImpl();  

		Student student = dao.findStudentById(id);

		out.print("<form action='UpdateServlet' method='get'>");

		out.print("<input type='text' name='id' value='" + student.getId() + "'>");
		out.print("<input type='text' name='name' value='" + student.getName() + "'>");
		out.print("<input type='text' name='marks' value='" + student.getMarks() + "'>");

		out.print("<input type='submit' value='UPADTE'>");
		out.print("</form>");

	}

}