package com.ExcelR;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class DisplayEmp {

	public static void main(String[] args) throws SQLException {
		String query="select * from employee";
		DriverManager.registerDriver(new Driver());
	Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3307/company",  "root", "Noodles@123");
	Statement s = con.createStatement();
	ResultSet rs = s.executeQuery(query);
	while(rs.next()) {
		System.out.println("employee Id :" +rs.getInt(1));
		System.out.println("employee name :" +rs.getString(2));
		System.out.println("employee department :" +rs.getString(3));
		System.out.println("employee salary :" +rs.getDouble(4));
		
		System.out.println("===========================");
		
	}
	   s.close();
	   con.close();
		
		// TODO Auto-generated method stub

	}

}
