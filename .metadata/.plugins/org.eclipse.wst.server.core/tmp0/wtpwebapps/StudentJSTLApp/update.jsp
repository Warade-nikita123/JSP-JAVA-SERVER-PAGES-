<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@page import="com.model.Student"%>
<%@page import="com.dao.StudentDAOImpl"%>
<%@page import="com.dao.StudentDAO"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
int id=Integer.parseInt(request.getParameter("id"));
StudentDAOImpl dao=new StudentDAOImpl();
Student student=dao.findStudentById(id);
request.setAttribute("stud",student);
%>

<h1>STUDENT UPADTE FORM</h1>

<form action="UpdateServlet" method="get">
Id : <input type="text" name="id" value="${requestScope.stud.id }"> <br>
NAME : <input type="text" name="name" value="${requestScope.stud.name }"> <br>
MARKS : <input type="text" name="marks" value="${requestScope.stud.marks }"> <br>

</form>

<input type="submit" value="UPDATE">

</body>
</html>