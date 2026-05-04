<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration</title>

<!-- Bootstrap 5 CDN -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">

            <div class="card shadow">
                <div class="card-header text-center bg-primary text-white">
                    <h4>Registration Form</h4>
                </div>

                <div class="card-body">
                
             <span class ="text-success">${msg }</span>
             <span class="text-danger">${err }</span>
             
             
                    <form action="reg" method="post">

                        <!-- Username -->
                        <div class="mb-3">
                            <label class="form-label">Username</label>
                            <input type="text" name="Name" class="form-control"
                                   placeholder="Enter Username">
                        </div>

                        <!-- Email -->
                        <div class="mb-3">
                            <label class="form-label">Email</label>
                            <input type="email" name="email" class="form-control"
                                   placeholder="Enter Email">
                        </div>

                        <!-- Password -->
                        <div class="mb-3">
                            <label class="form-label">Password</label>
                            <input type="password" name="pass" class="form-control"
                                   placeholder="Enter Password">
                        </div>

                        <!-- Gender -->
                        <div class="mb-3">
                            <label class="form-label d-block">Gender</label>

                            <div class="form-check form-check-inline">
                                <input class="form-check-input" type="radio"
                                       name="gender" value="male">
                                <label class="form-check-label">Male</label>
                            </div>

                            <div class="form-check form-check-inline">
                                <input class="form-check-input" type="radio"
                                       name="gender" value="female">
                                <label class="form-check-label">Female</label>
                            </div>
                        </div>

                        <!-- Language -->
                        <div class="mb-3">
                            <label class="form-label d-block">Language</label>

                            <div class="form-check form-check-inline">
                                <input class="form-check-input" type="checkbox"
                                       name="lang" value="hin">
                                <label class="form-check-label">Hindi</label>
                            </div>

                            <div class="form-check form-check-inline">
                                <input class="form-check-input" type="checkbox"
                                       name="lang" value="eng">
                                <label class="form-check-label">English</label>
                            </div>

                            <div class="form-check form-check-inline">
                                <input class="form-check-input" type="checkbox"
                                       name="lang" value="guj">
                                <label class="form-check-label">Gujarati</label>
                            </div>
                        </div>

                        <!-- Country -->
                        <div class="mb-3">
                            <label class="form-label">Country</label>
                            <select name="country" class="form-select">
                                <option value="">--- Select Country ---</option>
                                <option value="in">India</option>
                                <option value="usa">USA</option>
                                <option value="ame">America</option>
                            </select>
                        </div>

                        <!-- Address -->
                        <div class="mb-3">
                            <label class="form-label">Address</label>
                            <textarea name="address" class="form-control"
                                      rows="3"></textarea>
                        </div>

                        <!-- Buttons -->
                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-success">
                                Register
                            </button>
                            <button type="reset" class="btn btn-secondary">
                                Reset
                            </button>
                        </div>
						<br>                        
                        <a href="index.jsp">Already Registered ?.....login here.</a>
                        

                    </form>
                </div>
            </div>

        </div>
    </div>
</div>

</body>
</html>
