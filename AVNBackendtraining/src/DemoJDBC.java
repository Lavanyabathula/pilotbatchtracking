//JDBC   ---> Java database connectivity (API)
//  java  -->JDBC---> Database
//  Drivers ---> type 1,2,3,4
//  1. install database
// 2. download database related jar file and add to project

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.DriverManager;
public class DemoJDBC {
	private static String USERNAME="postgres";
	private static String PWD="Admin123";
	private static String URL="jdbc:postgresql://localhost:5433/AVN";
	
	public static void main(String args[]) throws ClassNotFoundException, SQLException {
	
		//loading the driver
	Class.forName("org.postgresql.Driver");
	System.out.println("Driver loaded");

	
	//	//establish the connection

    Connection con=DriverManager.getConnection(URL,USERNAME,PWD);
	System.out.println("connection established");

	
	  //execte the query
    String query="insert into student values(103,'Abc','CSE')";
	//Create statement
    PreparedStatement stmt=con.prepareStatement(query);
    
      stmt.executeUpdate();
      System.out.println("1 record inserted");
   
//    ResultSet rs= stmt.executeQuery(query);
//     while(rs.next()) {
//    	System.out.println(rs.getInt(1) +" "+ rs.getString(2) +" "+
//                                                    rs.getString(3));
//    	
//    }
    
     con.close();
     stmt.close();
	}
}
