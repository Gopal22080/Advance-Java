<%@page import="model.student" %>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!-- 01-page ne view karva mate new JSP een jarikh edit kairuu -->    
<!-- paccchi web.jsp ma display no button add kairu -->
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">

</head>
<body>
<div class = "container">
	<div class ="row">
		<div class="col-8 mx-auto mt-3 p-5 card">
		<h2>Student Detail</h2>
		<hr>
<!-- 0 20 - ma Table banaivo  -->
<table class ="table">
<tr>
<th>Id</th>
<th>Name</th>
<th>Email</th>
<th>Phone</th>
<th colspan="2">Action</th><!--  -->
</tr>

	<%
/*0 18  aahiya arrayFormat ma convert kairuu  */	
	ArrayList<student> al = (ArrayList)request.getAttribute("deta");
	// 0 19 for loop na help thi student st ne lei ne Student st : al ma lidhuu
	for(student st : al)
	{ %>
	<tr>
<!--  0 21 ene scripllect na help thii st ma thii get karaivuu -->
	<td><%=st.getId()%></td>
	<td><%=st.getName() %></td>
	<td><%=st.getEmail() %></td>
	<td><%=st.getPhone() %></td>
	<td><a href="delete?sid=<%=st.getId()%>" class="btn btn-danger">Delete</a></td>
	<td><a href="update?uid=<%=st.getId()%>" class="btn btn-primary">Update</a></td>
	</tr>
	
	<% }
	%>
	</table>
	<!--0 22 baddho data aave etle paccho web.jsp par java mate  Back to Registration....  -->
	<a href="web.jsp" class="btn btn-success">Back to Registration.....</a>
	<!-- 0 23 View Thaii giyoo iske baad delete D1 -->
	
	</div>
	</div>
	</div>
</body>
</html>