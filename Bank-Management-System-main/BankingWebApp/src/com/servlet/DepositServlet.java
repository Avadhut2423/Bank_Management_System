package com.servlet;
//package com.servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

import com.dao.UserDAO;
import com.model.User;

public class DepositServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            res.sendRedirect("login.jsp");
            return;
        }

        double amount = Double.parseDouble(req.getParameter("amount"));

        // Update balance in database
        boolean success = UserDAO.deposit(user.getId(), amount);

        if (success) {
            user.setBalance(user.getBalance() + amount); // update in session
            session.setAttribute("user", user); // update session user
            res.sendRedirect("dashboard.jsp");
        } else {
            res.getWriter().println("❌ Deposit Failed. Try again.");
        }
    }
}

