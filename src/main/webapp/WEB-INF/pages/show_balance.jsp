<%@page import="java.util.Random"%>
<%@ page isELIgnored="false"%>


<h1 style="color: blue; text-align: center"> Show Balance Page</h1>

<br><br>
<b> balance:: <%= new Random().nextInt(1000000) %></b><br><br>
<a href="./"> Home</a>

<br><br>
<a href="logout">logout</a>