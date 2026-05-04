<%@page import="model.student4" %>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" errorPage="error.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration From</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">

</head>
<body>

<div class="container">
		<div class="row">
			<div class="col-8 mx-auto mt-3 p-5 card">
			<h2>Student Details</h2>
			<hr>
<table class="table">
	<tr>
	<th>Id</th>
	<th>Name</th>
	<th>Age</th>
	<th>Action</th>
	</tr>
	<%
	ArrayList<student4> al = (ArrayList)request.getAttribute("deta");
	for(student4 st : al){%>
		
		<tr>
		<td><%=st.getId() %></td>
		<td><%=st.getName() %></td>
		<td><%=st.getAge() %></td>
		<td><a href="delete?sid=<%=st.getId()%>" class="btn btn-success" >Delete</a></td>
		<!--aahiya URl banaivuu....  -->
		</tr>
		
	<%}
	%>
	</table>
	
	<a href="Index4.jsp" class="btn btn-success">Back to Register</a>
	</div>
	</div>
	</div>
	
	
</body>
</html>