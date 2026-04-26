<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--
  Created by IntelliJ IDEA.
  User: sakshamloona9
  Date: 12/18/2025
  Time: 11:34 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>My Website</title>
</head>
<body>
<center>
    <h1>Please Login</h1>
    <form:form action="login" modelAttribute="user" method="post">
        <table>
            <tr>
                <td>NAME:</td>
                <td>
                    <form:input path="name"/>
                </td>
            </tr>
            <tr>
                <td>AGE:</td>
                <td>
                    <form:input path="age"/>
                </td>
            </tr>
        </table>
        <input type="submit" value="Login"/>
    </form:form>
</center>
</body>
</html>
