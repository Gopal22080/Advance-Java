
<%@page import="model.student5" %>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

</head>
<body>

<div class="container">
		<div class="row">
			<div class="col-8 mx-auto mt-3 p-5 card">


<h2>Students Details</h2>
<table class="table">
<tr>
<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Phone</th>
<th>Action</th>
</tr>

<%

ArrayList<student5> al = (ArrayList)request.getAttribute("deta");
for(student5 st : al){ %>
	
	<tr>
	<td><%=st.getId() %></td>
	<td><%=st.getName() %></td>
	<td><%=st.getEmail() %></td>
	<td><%=st.getPhone() %></td>
	<td><a href="delete?sid=<%=st.getId()%>" class="btn btn-danger">Delete</a></td>
	<td><a>Edit</a></td>
	</tr>
	
 <% }
%>
</table>
	 <a href="crud5.jsp" class="btn btn-success">Back to Registration.....</a>

</div>
</div>
</div>

</body>
</html>