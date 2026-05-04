<%@page import="model.Index"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>\
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">

</head>
<body>
<div class="container">
		<div class="row">
		<div class="col-5 mx-auto mt-3  p-5 card ">
<h1>Student Detail</h1>
<table class="table">

<tr>
<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Phone</th>
<th>Action</th>
</tr>



<%
ArrayList<Index> al = (ArrayList)request.getAttribute("deta");
for(Index in : al){
	%>
	<tr>
	<td><%=in.getId() %></td>
	<td><%=in.getName() %></td>
	<td><%=in.getEmail() %></td>
	<td><%=in.getPhone() %></td>
	<td><a href="delete?sid=<%=in.getId()%>">Delete</a></td>
	</tr>
	
	
<% }
%>
</table>
<a href="Index.jsp">Back To Registration</a>
	</div>
			</div>
			
					</div>
</body>
</html>