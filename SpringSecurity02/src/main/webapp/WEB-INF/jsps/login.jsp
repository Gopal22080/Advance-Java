<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>


<style>
    /* Full page center */
    body {
        margin: 0;
        padding: 0;
        height: 100vh;
        display: flex;
        justify-content: center;   /* horizontal center */
        align-items: center;       /* vertical center */
        background-color: #f2f2f2;
        font-family: Arial, sans-serif;
    }

    /* Login box */
    .login-box {
        background: white;
        padding: 30px;
        border-radius: 10px;
        box-shadow: 0 0 10px rgba(0,0,0,0.1);
        width: 300px;
        text-align: center;
    }

    h1 {
        margin-bottom: 20px;
    }

    input {
        width: 90%;
        padding: 8px;
        margin: 10px 0;
        border-radius: 5px;
        border: 1px solid #ccc;
    }

    button {
        width: 100%;
        padding: 10px;
        background-color: #007bff;
        color: white;
        border: none;
        border-radius: 5px;
        cursor: pointer;
    }

    button:hover {
        background-color: #0056b3;
    }

    .success {
        color: green;
        margin-bottom: 10px;
    }
</style>

</head>
<body>

<form method="post" action="/doLogin">
<h1>Login</h1>
 <!-- 
    CSRF TOKEN (VERY IMPORTANT)
   Ye Spring Security ka security feature hai
  Server ek unique token generate karta hai
  Form submit hote time ye token server ko wapas jata hai
        
  WHY IMPORTANT:
    Ye ensure karta hai ki request genuine user se aa rahi hai
  	CSRF (Cross-Site Request Forgery) attack se bachata hai
  AGAR NAHI ADD KIYA:
   Server request ko reject kar dega
  403 Forbidden error aayega
  Ya login fail / redirect loop ho sakta hai

 Simple: Token nahi = Trust nahi = Request reject
    -->

    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>

    <label>Username :</label>
    <input type="text" name="username"><br><br>
    
    <label>Password :</label>
    <input type="password" name="password"><br><br>
    
    <button type="submit">Login</button>

</form>

</body>
</html>