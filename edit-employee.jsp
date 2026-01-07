<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.model.Employee" %>
<%
Employee employee =(Employee)request.getAttribute("employee");
%>    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Employee</title>
<style>
body{
   background:linear-gradient(120deg,#ffb347,#ffcc33);
   font-family:Segoe UI;
   display:flex;
   justify-content:center;
   align-items:center;
   height:100vh;
}
.box{
   background:#fff;
   padding:35px;
   width:360px;
   border-radius:15px;
   box-shadow:0 20px 40px rgba(0,0,0,.25);
   border-top:6px solid #ef6c00;
}
h1{
   text-align:center;
   color:#ef6c00;
}
input{
   width:100%;
   padding:10px;
   margin:8px 0;
   border-radius:6px;
   border:1px solid #ccc;
}
button{
   width:100%;
   padding:10px;
   margin-top:15px;
   background:#ef6c00;
   color:white;
   border:none;
   border-radius:6px;
   font-size:16px;
   cursor:pointer;
   transition:.3s;
}
button:hover{
   background:#e65100;
   transform:scale(1.05);
}
a{
   display:block;
   text-align:center;
   margin-top:15px;
   text-decoration:none;
   color:#ef6c00;
}
</style>
</head>
<body>
<div class="box">
<h1>Edit Employee</h1>
<form action="edit-employee" method="post">
   <!-- ID -->
   <input type="hidden" name="eno"
          value="<%=employee.getEno()%>">
   <!-- NAME -->
   <input type="text" name="ename"
          value="<%=employee.getEname()%>" required>
   <!-- AGE -->
   <input type="number" name="esal"
          value="<%=employee.getEsal()%>" required>
   <!-- COURSE -->
   <input type="text" name="eaddr"
          value="<%=employee.getEaddr()%>" required>
   <button>Update Employee</button>
</form>
<a href="employees">← Back</a>
</div>
</body>
</html>