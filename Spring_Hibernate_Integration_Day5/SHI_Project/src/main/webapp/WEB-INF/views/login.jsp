<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login</title>
</head>
<body>
<center>
    <h1>Please Login</h1>
    <form:form action="login" method="post" modelAttribute="customer">
        <table>
            <tr>
                <td>Name: </td>
                <td>
                    <form:input path="name"/>
                    <form:errors path="name" cssClass="error"/>
                </td>
            </tr>
            <tr>
                <td>Age: </td>
                <td>
                    <form:input path="age"/>
                    <form:errors path="age" cssClass="error"/>
                </td>
            </tr>
            <tr>
                <td>Address: </td>
                <td>
                    <form:input path="address"/>
                    <form:errors path="address" cssClass="error"/>
                </td>
            </tr>
        </table>
        <input type="submit" value="Login">
    </form:form>
</center>
</body>
<style>
    .error{
        font-size: 15px;
        color: red;
    }
</style>
</html>
