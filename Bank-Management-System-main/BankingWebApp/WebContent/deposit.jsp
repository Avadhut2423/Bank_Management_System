<%@ page session="true" %>
<%
    if (session.getAttribute("user") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Deposit</title>
</head>
<body>
    <h2>Deposit Amount</h2>

    <form action="DepositServlet" method="post">
        Enter amount: <input type="number" name="amount" step="0.01" required><br><br>
        <input type="submit" value="Deposit">
    </form>

    <a href="dashboard.jsp">⬅ Back to Dashboard</a>
</body>
</html>
