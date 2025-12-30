package com.ExcelR;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import com.mysql.cj.jdbc.Driver;

public class FetchAndDisplay {

	public static void main(String[] args) throws SQLException {
		Scanner sc=new Scanner(System.in);
		 System.out.println("enter emp_id : ");
		 int id=sc.nextInt();
		 
		 System.out.println("enter emp name : ");
		 String emp_name=sc.next();
		 
		 System.out.println("enter emp_dept :");
		 String emp_dept=sc.next();
		 
		 System.out.println("Enter emp salary : ");
		 double salary=sc.nextDouble();
		 
		 DriverManager.registerDriver(new Driver());
		 Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3307/company?user=root&password=Noodles@123");
		
	       PreparedStatement ps = con.prepareStatement("insert into  employee values(?,?,?,?)");
	       ps.setInt(1, id);
	       ps.setString(2, emp_name);
	       ps.setString(3, emp_dept);
	       ps.setDouble(4, salary);
	
	       ps.execute();
	              
	              System.out.println("employee recored " + emp_name);
	              
	      ps.close();
	      con.close();
	     
	              
	              
		 
		 
		// TODO Auto-generated method stub

	}

}
