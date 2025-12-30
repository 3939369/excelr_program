package com.ExcelR;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import com.mysql.cj.jdbc.Driver;

public class FetchRecord2 {

	public static void main(String[] args) throws SQLException {
		String query="Select id , name from toys  where id=? and name=? ";
		Scanner sc= new Scanner(System.in);
		System.out.println("enter id :");
		int id=sc.nextInt();
		
		System.out.println("enter name :");
		String name=sc.next();
		
	    DriverManager.registerDriver(new Driver());
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3307/database1", "root", "Noodles@123");
          PreparedStatement ps = con.prepareStatement(query);
          ps.setInt(1, id);
          ps.setString(2, name);
//      	System.out.println( s.execute(query));
	   ResultSet res=ps.executeQuery();
	   
	   if(res.next()) {
		   System.out.println("ID :"+res.getInt(1));
		   System.out.println("Name :"+ res.getString(2));
//		   System.out.println("Price :" +res.getDouble(3));
//		   System.out.println("Quantity :" +res.getInt(4));
		   
		   System.out.println("===================");
	   }
	   else {
		   System.out.println("No toy data found with " +id +" and "+name);
	   }
	   
	   ps.close();
	   con.close();
	  
		// TODO Auto-generated method stub

	}

}
