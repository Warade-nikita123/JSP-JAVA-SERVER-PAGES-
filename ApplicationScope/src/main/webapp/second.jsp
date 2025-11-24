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
<% Student student=(Student)application.getAttribute("stud"); %>

<h1>
<%=student.getId()%>
<%=student.getName()%>
<%=student.getMarks()%>
<hr>




</h1>

</body>
</html>