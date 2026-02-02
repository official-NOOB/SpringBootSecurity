<%@page import="java.util.Random"%>
<%@ page isELIgnored="false"%>


<h1 style="color: red; text-align: center"> Loan Approve page</h1>

<br><br>

<b>You are approved for loan amount :: <%=new Random().nextInt(100000000) %></b><br><br>

<a href="./"> Home</a>

<br><br>
<a href="logout">logout</a>