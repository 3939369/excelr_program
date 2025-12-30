package com.ExcelR;

 
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
 
import java.util.Scanner;

import com.mysql.cj.jdbc.Driver;

public class UpdateEmp {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		
		String query="update employee set emp_name=? where emp_id=?";
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter employee id :");
		int id=sc.nextInt();
		
		System.out.println("Enter employee salary");
 		String name= sc.next();
		DriverManager.registerDriver(new Driver());
	    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3307/company", "root", "Noodles@123");
          PreparedStatement ps = con.prepareStatement(query);
         ps.setString(1, name);
         ps.setInt(2, id);
     int res =ps.executeUpdate();
        if(res>0) {
        	System.out.println("data updated Sucessfully");
        }
        else {
        	System.err.println("id doesn't exist in database");
        }
        
		

	}

}
