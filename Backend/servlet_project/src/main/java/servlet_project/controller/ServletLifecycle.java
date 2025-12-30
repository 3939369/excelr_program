package servlet_project.controller;

import java.io.IOException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;


@WebServlet("/lifeCycle")

public class ServletLifecycle extends GenericServlet {
	public ServletLifecycle() {
		System.out.println("instance Members are loaded..!!");
	}

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("Services Method...!!");
		
	}
	@Override
	public void init() throws ServletException {
		// TODO Auto-generated method stub
		 System.out.println("init method...!!!");
	}
	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		 System.out.println("Destroy Method...!!");
	}
	
	
	static{
		System.out.println("Class Members are loaded");
	}
	

}
