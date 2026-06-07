package com.utility;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnections {
	private static final String url="jdbc:mysql://localhost:3306/jdbc100";
	private static final String username="root";
	private static final String password="root";
	public static Connection jdbcConnection()
	{
	Connection con=null;	
	try
	{
	Class.forName("com.mysql.cj.jdbc.Driver");
	 con=DriverManager.getConnection(url,username,password);
	}
	catch(ClassNotFoundException e)
	{
		e.printStackTrace();
	}
	catch(SQLException r)
	{
		r.printStackTrace();
	}
	return con;

}
}
