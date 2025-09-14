<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<html>
<head><title>Register</title></head>
<body>
    <h2>User Registration</h2>
    <form action="RegisterServlet" method="post">
        Name: <input type="text" name="name" required><br><br>
        Password: <input type="password" name="password" required><br><br>
        Balance: <input type="number" name="balance" step="0.01" required><br><br>
        <input type="submit" value="Register">
    </form>
</body>
</html>
