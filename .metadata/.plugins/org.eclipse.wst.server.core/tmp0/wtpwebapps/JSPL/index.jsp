<%@page import="java.util.Scanner"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" errorPage="error.jsp"%>
<%-- <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="sql" %> --%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%--      <c:out value="hello"></c:out>
 --%>     
     
     
    
  <%--    <sql:setDataSource deiver="com.mysql.cj.jdbc.Driver" url="jdbc:mysql://localhost:3306/28aug_2025_java" user="root" password="B8214368" var="ds">
     
     <sql:query var ="data" dataSource="${ds}"> 
     select * from student;
     </sql:query> --%>
     
     
     
     	<%!   /* Declaration Tag Declare karva mate */ 
     public int k;
     %>
     
     <!-- {Scriptlet tag} normal input lakhva mate -->
    <%
    /* int a = 10;
    int b = 20;
    int c = a +b;
    int x = k/0; */
    
    int a[] = new int[5];
    a[7] = 45;
    
    Scanner sc = new Scanner(System.in);// aa pam upar inport thai jaya Scanner 
    //Page Derictiv
    
    %>


    
    <!-- Expressioon Tag -->
    <%-- <%=c %>  --%>
     
     
     
</body>
</html>