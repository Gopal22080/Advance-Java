<%@page import="model.Student"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student List</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body {
        background: linear-gradient(135deg, #2c3e50, #4ca1af);
        min-height: 100vh;
    }
    .card {
        border-radius: 20px;
    }
    .table {
        border-radius: 10px;
        overflow: hidden;
    }
    .btn {
        border-radius: 8px;
    }
</style>

</head>
<body>

<div class="container py-5">
    <div class="row">
        <div class="col-10 mx-auto">

            <div class="card shadow-lg p-4">

                <h2 class="text-center mb-3">📋 Student Details</h2>
                <p class="text-center text-muted">All registered students</p>
                <hr>

                <div class="table-responsive">
                    <table class="table table-hover table-bordered text-center align-middle">

                        <thead class="table-dark">
                            <tr>
                                <th>Sr No</th>  <!-- 🔥 change -->
                                <th>Name</th>
                                <th>Email</th>
                                <th>Phone</th>
                                <th colspan="2">Action</th>
                            </tr>
                        </thead>

                        <tbody>

                        <%
                        ArrayList<Student> al = (ArrayList<Student>) request.getAttribute("data");
                        int count = 1;   // 🔥 counter add

                        if(al != null && !al.isEmpty()){
                            for(Student st : al){
                        %>

                            <tr>
                                <td><%=count++%></td>  <!-- 🔥 yaha change -->
                                <td class="fw-semibold"><%=st.getName()%></td>
                                <td><%=st.getEmail()%></td>
                                <td><%=st.getPhone()%></td>

                                <td>
                                    <a href="delete?sid=<%=st.getId()%>" 
                                       class="btn btn-danger btn-sm"
                                       onclick="return confirm('Are you sure you want to delete?');">
                                       Delete
                                    </a>
                                </td>

                                <td>
                                    <a href="edit?eid=<%=st.getId()%>" 
                                       class="btn btn-primary btn-sm">
                                       Update
                                    </a>
                                </td>
                            </tr>

                        <%
                            }
                        } else {
                        %>
                            <tr>
                                <td colspan="6" class="text-danger fw-bold">
                                    ❌ No Records Found
                                </td>
                            </tr>
                        <%
                        }
                        %>

                        </tbody>

                    </table>
                </div>

                <div class="text-center mt-3">
                    <a href="index.jsp" class="btn btn-success px-4">
                        ➕ Back to Register
                    </a>
                </div>

            </div>

        </div>
    </div>
</div>

</body>
</html>