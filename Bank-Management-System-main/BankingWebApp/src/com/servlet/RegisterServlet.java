package com.servlet;

import javax.servlet.*;
import javax.servlet.http.*;

import com.dao.UserDAO;
import com.model.User;

import java.io.IOException;

public class RegisterServlet extends HttpServlet {

	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		String name = req.getParameter("name");
		String password = req.getParameter("password");
		double balance = Double.parseDouble(req.getParameter("balance"));

		User user = new User(name, password, balance);
		UserDAO dao = new UserDAO();

		boolean isRegistered = dao.register(user);

		if (isRegistered) {
			res.sendRedirect("login.jsp"); // Forward to login page on success
		} else {
			res.getWriter().println("❌ Registration Failed. Try Again.");
		}
	}
}
