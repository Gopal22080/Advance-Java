<%@page import="model.student6" %>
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

<div class="containar">
 	<div class="row">
 		<div class="col-8 mx-auto mt-5 p-3 card">
 		<h2>Student Detail</h2>
	<table class="table">
	<tr>
	<th>Name</th>
	<th>Age</th>
	</tr>

<%
    ArrayList<student6> al = (ArrayList)request.getAttribute("deta");
    for(student6 st : al){ %>
   		<tr>
   		<td><%=st.getName() %></td>
   		<td><%=st.getAge() %></td>
   		
   		</tr>
   	 	
   <%}
   %>
   
</table>
<a href="form.jsp" class="btn btn-success">Back to Registration......</a>
</div>
</div>
</div>

</body>
</html>