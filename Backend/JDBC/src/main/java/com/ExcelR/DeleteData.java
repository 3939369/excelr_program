package com.ExcelR;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.mysql.cj.jdbc.Driver;

public class DeleteData {

	public static void main(String[] args) throws SQLException {
		String query="delete  from toys  where id=? ";
		Scanner sc= new Scanner(System.in);
		System.out.println("enter id :");
		int id=sc.nextInt();
		
		 
		
	    DriverManager.registerDriver(new Driver());
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3307/database1", "root", "Noodles@123");
          PreparedStatement ps = con.prepareStatement(query);
          ps.setInt(1, id);
          
//      	System.out.println( s.execute(query));
	   int res=ps.executeUpdate();
	   
	   if(res>0) {
		   System.out.println("toy deleted Sucessfully");
		    
	   }
	   else {
		   System.out.println("Toy id : "+id+" is not exist");
	   }
	   
	   ps.close();
	   con.close();

	}

}
