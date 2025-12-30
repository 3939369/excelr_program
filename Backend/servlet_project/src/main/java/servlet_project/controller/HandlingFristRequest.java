package servlet_project.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/backendRequest")
public class HandlingFristRequest  extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("Request handled in java Class");	
		PrintWriter writer=res.getWriter();
		writer.println("<h1 style='Color:red;text-align:center;'>"
				+ "Getting Response from Java Backend Class"
				+"</h1>");
		
	}
	

}
