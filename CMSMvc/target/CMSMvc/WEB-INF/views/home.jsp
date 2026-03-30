<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<body>

<h2>Course List</h2>

<table border="1">

<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Instructor</th>
    <th>Action</th>
</tr>

<c:forEach var="c" items="${courses}">
<tr>
    <td>${c.id}</td>
    <td>${c.name}</td>
    <td>${c.instructor}</td>

    <td>
        <a href="edit?id=${c.id}">Edit</a> |
        <a href="delete?id=${c.id}" 
           onclick="return confirm('Are you sure?')">
           Delete
        </a> |
        <a href="add">Add</a>
    </td>
</tr>
</c:forEach>

</table>

</body>
</html>