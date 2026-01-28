package com.stavan;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/login")
public class RequestDispatcherDemo extends HttpServlet{
@Override
protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String email= req.getParameter("email1");
	String password = req.getParameter("pass1");
	
	PrintWriter out = resp.getWriter();
	
	if(email.equals("stavan@gmail.com") && password.equals("123")) {
		req.setAttribute("name_key", "Stavan Dalal");
		RequestDispatcher rd = req.getRequestDispatcher("/profile.jsp");
		rd.forward(req, resp);
	}else {
		resp.setContentType("text/html");
		out.println("<h3 style='color:red'>Email or Password did not match, Please Re-Enter Email and Password</h3><br/>");
		RequestDispatcher rd = req.getRequestDispatcher("/index.html");
		rd.include(req, resp);
	}
}
}
