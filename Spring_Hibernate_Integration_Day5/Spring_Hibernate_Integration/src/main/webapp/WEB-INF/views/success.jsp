<%--
  Created by IntelliJ IDEA.
  User: sakshamloona9
  Date: 12/19/2025
  Time: 11:46 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@page isELIgnored="false" %>
<html>
<head>
    <title>Success</title>
</head>
<body>
    <center>
        <h1>Logged In Successfully</h1>
        <h1>Total Students: ${students.size()}</h1>
        <table border="2">
            <tr>
                <th>Student Id</th>
                <th>Student Name</th>
                <th>Student Age</th>
            </tr>
            <c:forEach var="s" items="${students}">
                <tr>
                    <td>${s.id}</td>
                    <td>${s.name}</td>
                    <td>${s.age}</td>
                </tr>
            </c:forEach>
        </table>
    </center>
</body>
</html>
