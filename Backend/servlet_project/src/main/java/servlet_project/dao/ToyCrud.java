package servlet_project.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.mysql.cj.jdbc.Driver;

import servlet_project.dto.Toy;

public class ToyCrud {
	public int insertToy(Toy toy) throws SQLException {
		int res = 0;

		DriverManager.registerDriver(new Driver());

		// Establish the connection

		Connection con = DriverManager
				.getConnection("jdbc:mysql://localhost:3307/database1?user=root&password=Noodles@123");

		PreparedStatement ps = con.prepareStatement("insert into toys values(?,?,?,?)");
		ps.setInt(1, toy.getId());
		ps.setString(2, toy.getName());
		ps.setDouble(3, toy.getPrice());
		ps.setInt(4, toy.getQuantity());

		// exceution of statement

		res = ps.executeUpdate();
		// close the objects.

		ps.close();
		con.close();

		return res;
	}
	public List<Toy> fetchToys() throws SQLException{
		 String query="Select * from toys";
	       DriverManager.registerDriver(new Driver());
	        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3307/database1", "root", "Noodles@123");
	          Statement s = con.createStatement();
//	      	System.out.println( s.execute(query));
		   ResultSet res=s.executeQuery(query);
		   List<Toy> list=new ArrayList<Toy>();
		   
		   while(res.next()) {
			   list.add(new Toy(res.getInt(1),res.getString(2),res.getDouble(3),res.getInt(4)));
			 
		   }
		   
		   s.close();
		   con.close();
		 
		
		return list;
		
	}
}
