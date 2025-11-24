<%@ page import="com.bean.Student" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>
<%
Student student=(Student)session.getAttribute("stud");
%>

<h1>
<%= student.getId()%><br>
<%= student.getName()%><br>
<%= student.getMarks()%><br>
<hr>

<h1>
${sessionScope.stud }
</h1>

<hr>
<h1>
${sessionScope.stud.id}<br>
${sessionScope.stud.name }<br>
${sessionScope.stud.marks }<br>
</h1>


</h1>
</body>
</html>