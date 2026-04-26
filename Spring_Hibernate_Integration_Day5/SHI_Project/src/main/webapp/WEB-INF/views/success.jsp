<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@page isELIgnored="false"%>
<html>
<head>
    <title>Success</title>
</head>
<body>
<center>
    <table border="2">
        <tr>
            <th>Customer Id</th>
            <th>Customer Name</th>
            <th>Customer Age</th>
            <th>Customer Address</th>
        </tr>
        <c:forEach var="s" items="${customers}">
            <tr>
                <td>${s.id}</td>
                <td>${s.name}</td>
                <td>${s.age}</td>
                <td>${s.address}</td>
            </tr>
        </c:forEach>
    </table>
</center>
</body>
</html>
