<%@page import= "model.ModelDetail" %>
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

<table class="table">
	
	<tr>
	<th>Id</th>
	<th>Name</th>
	<th>Email</th>
	<th>Phone</th>
	<th>Action</th>
	</tr>
<%
ArrayList<ModelDetail> al = (ArrayList)request.getAttribute("data");
for(ModelDetail md : al){ 
	%>
	<tr>
	<td><%=md.getId() %></td>
	<td><%=md.getName()%></td>
	<td><%=md.getEmail() %></td>
	<td><%=md.getPhone() %></td>
	<td><a href="delete?sid=<%=md.getId()%>" class="btn btn-danger">Delete</a></td>
	</tr>
<%
	}
%>
</table>
<a href="detail.jsp">Back To Registration</a>

</body>
</html>