<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="com.bean.Student" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<!-- Student student=new Student -->
<!-- useBean means Object creation -->
<hr>
<jsp:useBean id="student" class="com.bean.Student">
<!-- param means request.getParameter -->
<!-- property means class fields-->
<!-- name means object name -->
<jsp:setProperty property="id" name="student" param="id"/>
<jsp:setProperty property="name" name="student" param="name"/>
<jsp:setProperty property="marks" name="student" param="marks"/>
</jsp:useBean>
</hr>

<jsp:useBean id="student1" class="com.bean.Student">
<jsp:setProperty property="id" name="student" param="id"/>
<jsp:setProperty property="name" name="student" param="name"/>
<jsp:setProperty property="marks" name="student" param="marks"/>
</jsp:useBean>
<h1>
<jsp:getProperty property="id" name="student"/>
<jsp:getProperty property="name" name="student"/>
<jsp:getProperty property="marks" name="student"/>
</h1>

<%=student.getName() %>

<%
session.setAttribute("student",student);
%>
<h1>
<a href="show.jsp">Show</a>
</h1>
</body>
</html>