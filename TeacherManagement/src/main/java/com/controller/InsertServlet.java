package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.TeacherDAOImpl;
import com.dao.TeacherDAO;
import com.model.Teacher;

@WebServlet("/InsertServlet")
public class InsertServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public InsertServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		int id=Integer.parseInt(request.getParameter("id"));
		String name=request.getParameter("name");
		String subject=request.getParameter("subject");
		double salary=Double.parseDouble(request.getParameter("salary"));
		
		Teacher teacher= new Teacher(id,name,subject,salary);
		TeacherDAO dao=new TeacherDAOImpl();
		
		int count=dao.insertTeacher(teacher);
		if(count>=0) {
			out.print("<h1>SUCCESS</h1>");
			RequestDispatcher rd=request.getRequestDispatcher("display.jsp");
			rd.include(request, response);
		}
		else
			out.print("<h1>FAIL</h1>");
	}

}
