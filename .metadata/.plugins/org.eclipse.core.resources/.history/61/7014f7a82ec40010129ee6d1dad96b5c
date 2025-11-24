<%@page import="com.model.Teacher"%>
<%@page import="java.util.List"%>
<%@page import="com.dao.TeacherDAOImpl"%>
<%@page import="com.dao.TeacherDAO"%>
<%@page import="java.util.Iterator"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Teacher Details</title>
<link rel="stylesheet" href="css/table.css">
</head>
<body>
<%
TeacherDAO dao=new TeacherDAOImpl();
List<Teacher> teachersList=dao.getAllTeachers();
%>

<table>
		<tr>
			<th>TEACHER_ID</th>
			<th>TEACHER_NAME</th>
			<th>SUBJECT</th>
			<th>SALARY</th>
			<th>DELETE</th>
			<th>UPDATE</th>
		</tr>

		<%
		Iterator<Teacher> itr = teachersList.iterator();
		while (itr.hasNext()) {
			Teacher teacher = itr.next();
		%>

		<tr>
			<td><%=teacher.getTeacher_id() %></td>
			<td><%=teacher.getTeacher_name() %></td>
			<td><%=teacher.getSubject() %></td>
			<td><%=teacher.getSalary()%></td>
			<td>
				<%
				out.print("<a href='DeleteServlet?id=" +teacher.getTeacher_id() + "'>" + "DELETE" + "</a>");
				%>
			</td>
			<td>
				<%
				out.print("<a href='update.jsp?id=" + teacher.getTeacher_id() + "'>" + "UPDATE" + "</a>");
				%>
			</td>
		</tr>
		<%
		}
		%>
	</table>

</body>
</html>