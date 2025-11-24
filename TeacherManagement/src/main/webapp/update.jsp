<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@page import="com.model.Teacher"%>
<%@page import="com.dao.TeacherDAOImpl"%>
<%@page import="com.dao.TeacherDAO"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="css/form.css">
</head>
<body>
<%
int id=Integer.parseInt(request.getParameter("id"));
TeacherDAO dao=new TeacherDAOImpl();
Teacher teacher=dao.findTeacherById(id);
request.setAttribute("teacher",teacher);
%>

<h1>VEHICLE UPADTE FORM</h1>

<form action="UpdateServlet" method="get">
VEHICLE_ID : <input type="text" name="id" value="${requestScope.teacher.teacher_id}"> <br>
MODEL : <input type="text" name="name" value="${requestScope.teacher.teacher_name }"> <br>
BRAND : <input type="text" name="subject" value="${requestScope.teacher.subject }"> <br>
PRICE:<input type="text" name="salary" value="${requestScope.teacher.salary }"> <br>
<input type="submit" value="UPDATE">
</form>



</body>
</html>