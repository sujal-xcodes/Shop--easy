package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/fs")

public class FirstServlet extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		PrintWriter pw=res.getWriter();
		res.setContentType("text/html");
		String user_name=req.getParameter("uname");
		String user_password=req.getParameter("upwd");
		System.out.println("UserName : "+user_name);
		System.out.println("Password :"+user_password);

		
		pw.println("<h1>Username : "+user_name+"</h1>");
		pw.println("<h1>Password : "+user_password+"</h1>");
	}

}
