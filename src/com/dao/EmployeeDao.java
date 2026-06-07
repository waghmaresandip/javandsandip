package com.dao;
import com.entity.Employee;
import com. utility.DbConnections;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java .sql.PreparedStatement;
import java.sql.ResultSet;

//import com.utility.DbConnections;
public class EmployeeDao {
	//public void createTable()
//{
	public String insertData(Employee employee)
		{
			
			Connection con= DbConnections.jdbcConnection();
			try
			{
				PreparedStatement pst=con.prepareStatement("insert into employee values(?,?,?,?)");
				pst.setInt(1,employee.getId());
				pst.setString(2, employee.getName());
				pst.setDouble(3, employee.getSalary());
				pst.setString(4, employee.getDep());
				pst.executeUpdate();
				
				
			}
			catch(SQLException o)
			{
				o.printStackTrace();
			}
		  return "employee inserted succsesfully";
		}
		public String getEmployee(ArrayList<Employee> employees)
		{
			Connection con=DbConnections.jdbcConnection();
			try
			{
				
			PreparedStatement pst=con.prepareStatement("insert into employee values(?,?,?,?)");
			for(Employee employee:employees)
			{
			pst.setInt(1,employee.getId());
			pst.setString(2,employee.getName());
			pst.setDouble(3,employee.getSalary());
			pst.setString(4, employee.getDep());
			pst.executeUpdate();
			}
			}
			catch(SQLException e)
			{
				e.printStackTrace();
			}
			
			
			
			return "insertted succsesfully";
		}
		
		/**
		 * @return
		 */
		public ArrayList<Employee> getAllEmployee()
		{
			ArrayList<Employee> employee=new ArrayList<Employee>();
			Connection com=DbConnections.jdbcConnection();
			
			try
			{
				
			PreparedStatement pst=com.prepareStatement("select * from employee");
			ResultSet rs=pst.executeQuery();
			while(rs.next())
			{
				int id=rs.getInt("id");
				String name=rs.getString("name");
				double salary=rs.getDouble("salary");
				String dep=rs.getString("dep");
				 Employee e=new Employee(id,name,salary,dep);
				
				employee.add(e);
			}
			
			}
			catch(SQLException e)
			{
				e.printStackTrace();
			}
			return employee;
		}
		public Employee getEmployeeById(int id)
		{
			Employee employee=null;
			Connection con=DbConnections .jdbcConnection();
			try
			{
			PreparedStatement pst= con.prepareStatement("select * from employee where id=?");
			pst.setInt(1,id);
			ResultSet rs=pst.executeQuery();
			while(rs.next())
			{
				int id1=rs.getInt("id");
				String name=rs.getString("name");
				double salary=rs.getDouble("salary");
				String dep=rs.getString("dep");
				 employee=new Employee(id1,name,salary,dep);
			}
			}
			catch(SQLException e1)
			{
				e1.printStackTrace();
			}
			return employee;
		}
		public String update3(Employee employee)
		{
			Connection con=DbConnections.jdbcConnection();
			try
			{
			PreparedStatement pst=con.prepareStatement("update employee set name=?,salary=?,dep=?where id=?");
			pst.setString(1,employee.getName());
			pst.setDouble(2, employee.getSalary());
			pst.setString(3, employee.getDep());
			pst.setInt(4, employee.getId());
			pst.executeUpdate();
			}
			catch(SQLException t)
			{
				t.printStackTrace();
			}
			return "updated succsesfully";
		}
		public String delete2(int id)
		{
			Connection con=DbConnections.jdbcConnection();
			try
			{
			PreparedStatement pst=con.prepareStatement("delete from employee where id=?");
			pst.setInt(1, id);
			}
			catch(SQLException y)
			{
				y.printStackTrace();
			}
			return "deleted succsesfully";
		}
		

		/*Connection con=DbConnections.jdbcConnection();
		try
		{
		
		Statement st=con.createStatement();
		st.execute("create table employee(id int,name varchar(40),salary float,dep varchar(40)) ");
		System.out.println("created");
		}
		catch(SQLException t)
		{
			t.printStackTrace();
		}
	}*/

	/*public static void main(String[] ars )
	{
		//new EmployeeDao().createTable();
		Employee e1=new Employee();
		e1.setId(2);
		e1.setName("rahul pande");
		e1.setSalary(2000);
		e1.setDep("sangli");
		new EmployeeDao().insertData(e1);
	
	}*/	

}
