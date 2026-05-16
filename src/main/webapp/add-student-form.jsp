<%--
  Created by IntelliJ IDEA.
  User: PC
  Date: 5/14/2026
  Time: 6:53 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add Student</title>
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
        <input type="hidden" name="command" value="ADD"/>
        <table>
            <tbody>
            <tr>
                <td><label>First name:</label></td>
                <td><input type="text" name="firstName"></td>
            </tr>
            <tr>
                <td><label>Last name:</label></td>
                <td><input type="text" name="lastName"></td>
            </tr>
            <tr>
                <td><label>email:</label></td>
                <td><input type="text" name="email"></td>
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
