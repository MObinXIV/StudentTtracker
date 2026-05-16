<%--
  Created by IntelliJ IDEA.
  User: PC
  Date: 5/14/2026
  Time: 6:53 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Update Student</title>
    <link type="text/css" rel="stylesheet" href="css/style.css">
    <link type="text/css" rel="stylesheet" href="css/add-student-style.css">
</head>
<body>

<div id="wrapper">
    <div id="header">
        <h2>Foobar University</h2>
    </div>
</div>

<div id="container">
    <h3>Add Student</h3>
    <form action="StudentControllerServlet" method="GET">
        <input type="hidden" name="command" value="UPDATE"/>
        <input type="hidden" name="studentId" value="${the_student.id}"/>
        <table>
            <tbody>
            <tr>
                <td><label>First name:</label></td>
                <td><input type="text" name="firstName"
                value="${the_student.firstName}"/></td>
            </tr>
            <tr>
                <td><label>Last name:</label></td>
                <td><input type="text" name="lastName" value="${the_student.lastName}"></td>
            </tr>
            <tr>
                <td><label>email:</label></td>
                <td><input type="text" name="email" value="${the_student.email}"></td>
            </tr>
            <tr>
                <td><label></label></td>
                <td><input type="submit" value="save" class="save"></td>
            </tr>
            </tbody>
        </table>
    </form>
    <div style="clear: both;"></div>
    <p>
        <a href="StudentControllerServlet">Back to List</a>
    </p>
</div>

</body>
</html>
