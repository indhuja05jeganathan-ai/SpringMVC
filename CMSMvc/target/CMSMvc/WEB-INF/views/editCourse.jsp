<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<body>

<h2>Edit Course</h2>

<form action="update" method="post">

<input type="hidden" name="id" value="${course.id}" />

Name:
<input type="text" name="name" value="${course.name}"><br><br>

Instructor:
<input type="text" name="instructor" value="${course.instructor}"><br><br>

<input type="submit" value="Update">

</form>

</body>
</html>