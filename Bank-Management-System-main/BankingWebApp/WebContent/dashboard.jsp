<%@ page import="com.model.User" %>
<%@ page session="true" %>
<%
    User loggedInUser = (User) session.getAttribute("user");

    if (loggedInUser == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard</title>
</head>
<body>
    <h2>Welcome, <%= loggedInUser.getName() %>!</h2>
    <p>Your balance is: ₹<%= loggedInUser.getBalance() %></p>

    <!-- ✅ Step 5: Easy navigation links -->
    <br>
    <a href="deposit.jsp">Deposit</a> | 
    <a href="withdraw.jsp">Withdraw</a> | 
    <a href="transactions.jsp">View Transactions</a> | 
    <a href="logout.jsp">Logout</a>
</body>
</html>
