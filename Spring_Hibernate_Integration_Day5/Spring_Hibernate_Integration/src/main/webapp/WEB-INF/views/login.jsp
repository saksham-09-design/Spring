<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--
  Created by IntelliJ IDEA.
  User: sakshamloona9
  Date: 12/19/2025
  Time: 11:39 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Student Registration Form</title>
</head>
<body>
<center>
    <form:form action="login" method="post" modelAttribute="student">
        <table>
            <tr>
                <td>Name: </td>
                <td>
                    <form:input path="name"/>
                </td>
            </tr>
            <tr>
                <td>Age: </td>
                <td>
                    <form:input path="age"/>
                </td>
            </tr>
        </table>
        <input type="submit" value="Login">
    </form:form>
</center>
</body>
</html>
