<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="from" %>    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<from:form action="addStudent" method="post" modelAttribute="st">
	<from:label path="name">Name</from:label>
	<from:input path="name"/>
	<from:label path="email">Email</from:label>
	<from:input path="email"/>
	<input type="submit">
</from:form>

</body>
</html>