<%@ page import ="model.index" %>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<table>
	<tr>
	<th>ID</th>
	<th>Name</th>
	<th>Email</th>
	<th>Action</th>
	</tr>
	
	<%
	ArrayList<index> al = (ArrayList)request.getAttribute("deta");
	for(index in : al){
		%>
		<tr>
		<td><%=in.getId() %></td>
		<td><%=in.getName() %></td>
		<td><%=in.getEmail() %></td>
		</tr>
		
	<% }
	%>
	</table>
	
</body>
</html>