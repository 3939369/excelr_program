package com.ExcelR;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class FetchRecord {

	public static void main(String[] args) throws SQLException {
	 String query="Select * from toys";
       DriverManager.registerDriver(new Driver());
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3307/database1", "root", "Noodles@123");
          Statement s = con.createStatement();
//      	System.out.println( s.execute(query));
	   ResultSet res=s.executeQuery(query);
	   
	   while(res.next()) {
		   System.out.println("ID :"+res.getInt(1));
		   System.out.println("Name :"+ res.getString(2));
		   System.out.println("Price :" +res.getDouble(3));
		   System.out.println("Quantity :" +res.getInt(4));
		   
		   System.out.println("===================");
	   }
	   
	   s.close();
	   con.close();
	 
	 
		
		
	 
	 
	 
	 
	 // TODO Auto-generated method stub
      /*
       excute()
       DML- data manipulation language
       (insert,update,delete) --false
       
       DQL - data query language
       (Select)-- true
       DML- exception
       
       excuteUpdated()--- 
       DML- return integer
       DQL - expection.
       */
	   
	   
	}

}
