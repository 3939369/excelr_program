package com.ExcelR;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class InsertData {
    public static void main(String[] args) throws SQLException {
    	Connection c = null;
    	Statement s = null;;
    	try {
        //            Class.forName("com.mysql.cj.jdbc.Driver");
		        	DriverManager.registerDriver(new Driver());
		        	 String url="jdbc:mysql://localhost:3307";
		        	 String user="root";
		        	 String pwd="Noodles@123";
		        	 
		            DriverManager.getConnection(url, user, pwd);
	                  c.createStatement();
	             s.execute("insert into database1.toys values(1,'superman',450,10)"); 
		            System.out.println("Inserted");
    	}
    	catch (Exception e) {
    		throw new RuntimeException(e);
    	}
    	finally {
    		s.close();
    		c.close();
    	}
    	

    }

}
