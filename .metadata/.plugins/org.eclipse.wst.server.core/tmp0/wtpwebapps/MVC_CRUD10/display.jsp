<%@page import="org.apache.jasper.tagplugins.jstl.core.ForEach"%>
<%@page import="model.Index" %>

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
<th>Password</th>
</tr>

<%

ArrayList<Index> al = (ArrayList)request.getAttribute("deta");
for(Index in: al){
	%>
	<tr>
	<td><%=in.getId() %></td>
		<td><%=in.getName() %></td>
		<td><%=in.getEmail() %></td>
		<td><%=in.getPhone() %></td>
</tr>
<%	}
%>
</table>
<a href="Index.jsp">Back to Registration!!!</a>
</body>
</html>