package com.servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

import com.dao.UserDAO;
import com.model.User;

public class WithdrawServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            res.sendRedirect("login.jsp");
            return;
        }

        double amount = Double.parseDouble(req.getParameter("amount"));

        if (amount > user.getBalance()) {
            res.getWriter().println("❌ Insufficient balance.");
            return;
        }

        // Update balance in DB
        boolean success = UserDAO.withdraw(user.getId(), amount);

        if (success) {
            user.setBalance(user.getBalance() - amount);  // Update session balance
            session.setAttribute("user", user);
            res.sendRedirect("dashboard.jsp");
        } else {
            res.getWriter().println("❌ Withdrawal failed.");
        }
    }
}

