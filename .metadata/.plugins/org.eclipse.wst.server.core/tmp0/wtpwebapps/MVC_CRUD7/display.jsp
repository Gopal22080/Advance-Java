<%@page import="model.Req" %>
<%@page import="org.apache.coyote.Request"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">

</head>
<body>

<div class="container">
	<div class="row">
	<div class="col-8 mx-auto mt-5 p-3 card">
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
	ArrayList<Req> al = (ArrayList)request.getAttribute("deta");
	for(Req re : al){%>
	
	<tr>
	<td><%=re.getId() %></td>
	<td><%=re.getName() %></td>
	<td><%=re.getEmail() %></td>
	<td><%=re.getPhone() %></td>	
	<td><a href="delete?sid=<%=re.getId()%>" class="btn btn-danger">Delete</a></td>
	</tr>	
	<%}
	%>
	
	</table>
			<a href="index.jsp" style="color: green">Back to Registration</a>
	
		</div>
			</div>
				</div>
</body>
</html>