<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>

<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f2f6fc;
        padding: 40px;
    }

    form {
        background: white;
        padding: 20px;
        width: 300px;
        border-radius: 8px;
        box-shadow: 0 0 10px rgba(0,0,0,0.1);
        margin-bottom: 30px;
    }

    label {
        font-weight: bold;
        display: block;
        margin-top: 10px;
    }

    input[type="text"] {
        width: 100%;
        padding: 6px;
        margin-top: 5px;
    }

    input[type="submit"] {
        margin-top: 15px;
        padding: 8px 15px;
        background-color: #007bff;
        color: white;
        border: none;
        border-radius: 4px;
        cursor: pointer;
    }

    input[type="submit"]:hover {
        background-color: #0056b3;
    }

    table {
        border-collapse: collapse;
        width: 60%;
        background-color: white;
    }

    th {
        background-color: #007bff;
        color: white;
        padding: 10px;
    }

    td {
        padding: 8px;
        text-align: center;
        border: 1px solid #ddd;
    }

    tr:nth-child(even) {
        background-color: #f9f9f9;
    }
</style>

</head>
<body>

<form:form action="addStudent" method="post" modelAttribute="st">
<form:hidden path="id"/>
    <form:label path="name">Name</form:label>
    <form:input path="name"/>

    <form:label path="email">Email</form:label>
    <form:input path="email"/>

    <input type="submit" value="Save Student">
</form:form>
s
<table>
<tr>
    <th>Id</th>
    <th>Name</th>
    <th>Email</th>
    <th colspan="2">Action</th>
</tr>

<c:forEach items="${students}" var="st">
<tr>
    <td>${st.id}</td>
    <td>${st.name}</td>
    <td>${st.email}</td>
    <td><a href="edit?id=${st.id}">Edit</a></td>
    <td><a href="delete?id=${st.id}">Delete</a></td>
	    
</tr>
</c:forEach>

</table>

</body>
</html>
