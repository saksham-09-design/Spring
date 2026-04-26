<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--
  Created by IntelliJ IDEA.
  User: sakshamloona9
  Date: 12/18/2025
  Time: 4:05 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login Page</title>
</head>
<body>
<center>
  <h1>Login Please</h1>
  <form:form action="login" modelAttribute="user">
    <table>
      <tr>
        <td>Employee Name: </td>
        <td>
          <form:input path="name"/>
          <form:errors path="name" cssClass="error"/>
        </td>
      </tr>
      <tr>
        <td>Employee Designation: </td>
        <td>
          <form:input path="desg"/>
          <form:errors path="desg" cssClass="error"/>
        </td>
      </tr>
      <tr>
        <td>Employee Salary: </td>
        <td>
          <form:input path="sal"/>
          <form:errors path="sal" cssClass="error"/>
        </td>
      </tr>
    </table>
    <input type="submit" value="Login">
  </form:form>
</center>
</body>
<style>
  .error{
    color: red;
    font-size: 15px;
  }
</style>
</html>
