<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Users</title>
</head>
<body>

<h2>All Users</h2>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Actions</th>
    </tr>

    <c:forEach var="user" items="${users}">
        <tr>
            <td>${user.id}</td>
            <td>${user.name}</td>
            <td>${user.email}</td>
            <td>

                <!-- Delete -->
                <form action="${pageContext.request.contextPath}/delete" method="post" style="display:inline;">
                    <input type="hidden" name="id" value="${user.id}" />
                    <input type="submit" value="Delete"/>
                </form>

                <!-- Update -->
                <form action="${pageContext.request.contextPath}/update" method="post" style="display:inline;">
                    <input type="hidden" name="id" value="${user.id}" />
                    <input type="text" name="name" value="${user.name}" />
                    <input type="text" name="email" value="${user.email}" />
                    <input type="submit" value="Update"/>
                </form>

            </td>
        </tr>
    </c:forEach>
</table>

<h3>Add User</h3>

<form action="${pageContext.request.contextPath}/add" method="post">
    Name: <input type="text" name="name"/>
    Email: <input type="text" name="email"/>
    <input type="submit" value="Add"/>
</form>

</body>
</html>
