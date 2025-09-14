<%@ page import="com.model.User, java.util.List, com.model.Transaction, com.dao.UserDAO" %>
<%@ page session="true" %>
<%
    // Get the logged-in user from session
    User user = (User) session.getAttribute("user");

    // Redirect to login page if user is not logged in
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    // Get transaction history from DAO
    List<Transaction> transactions = UserDAO.getTransactions(user.getId());
%>
<!DOCTYPE html>
<html>
<head>
    <title>Transaction History</title>
    <style>
        table {
            width: 60%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        th, td {
            padding: 10px;
            border: 1px solid #444;
            text-align: center;
        }
        th {
            background-color: #eee;
        }
    </style>
</head>
<body>
    <h2>
