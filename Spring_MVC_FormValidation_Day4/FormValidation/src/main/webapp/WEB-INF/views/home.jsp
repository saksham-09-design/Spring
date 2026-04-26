<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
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
                    <form:errors path="name" cssClass="error"/>
                </td>
            </tr>
            <tr>
                <td>AGE:</td>
                <td>
                    <form:input path="age"/>
                    <form:errors path="age" cssClass="error"/>
                </td>
            </tr>
        </table>
        <input type="submit" value="Login"/>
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
