package com.DaoPackage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.Entity.Employee;
import com.configuration.EmployeeConfiguration;

public class EmployeeDao {
	/*public void  createTable() throws ClassNotFoundException, SQLException {
		String query="create table employee(empid int,empname varchar(20),salary double,econtact long);";
		Connection conn=EmployeeConfiguration.getConnection();
		Statement st=conn.createStatement();
		st.execute(query);
		st.close();
		conn.close();
		
		
	}*/
	public void insert(Employee emp) throws ClassNotFoundException, SQLException
	{
		String query="insert into employee values(?,?,?,?);";
		Connection conn=EmployeeConfiguration.getConnection();
		PreparedStatement ps=conn.prepareStatement(query);  //PreparedStatement is Interface
		ps.setInt(1, emp.getEid());
		ps.setString(2,emp.getEname());
		ps.setDouble(3, emp.getEsalary());
		ps.setLong(4,emp.getEcontact());
		ps.execute();
		ps.close();
		conn.close();
	}
	
	
	public void update(Employee e1 , int eid) throws ClassNotFoundException, SQLException 
	{
		 String query ="update employee set empname=?, salary=?,econtact=? where empid=?;";
		 Connection conn = EmployeeConfiguration.getConnection();
		 PreparedStatement ps = conn.prepareStatement(query);
		 
		 ps.setString(1, e1.getEname());
		 ps.setDouble(2, e1.getEsalary());
		 ps.setLong(3, e1.getEcontact());
		 ps.setInt(4,eid);
		 
		 ps.execute();
		 ps.close();
		 conn.close();
	}
   
	 
	//get Single Data
	public void getSingleData(int eid) throws ClassNotFoundException, SQLException
	{
		String query="select * from employee where empid=?;";
		Connection conn=EmployeeConfiguration.getConnection();
		PreparedStatement ps=conn.prepareStatement(query);
		ps.setInt(1, eid);
		ResultSet rs=ps.executeQuery();
		 while(rs.next()) {
			 System.out.println(rs.getInt(1));
			 System.out.println(rs.getString(2));
			 System.out.println(rs.getDouble(3));
			 System.out.println(rs.getLong(4));

		 }
		 ps.close();
		 conn.close();
		
	} 
	//Fire Employee
	public void deleteData(int eid) throws ClassNotFoundException, SQLException
	{
		String query="delete from employee where empid=?;";
		Connection conn=EmployeeConfiguration.getConnection();
		PreparedStatement ps=conn.prepareStatement(query);
		ps.setInt(1, eid);
		ps.execute();
		ps.close();
		conn.close();	
	}
	public void showData() throws ClassNotFoundException, SQLException
	{
		String query="select * from employee;";
		Connection conn=EmployeeConfiguration.getConnection();
		PreparedStatement ps=conn.prepareStatement(query);
		ResultSet rs=ps.executeQuery();
		while(rs.next()) {
			 System.out.print(rs.getInt(1)+"   ");
			 System.out.print(rs.getString(2)+"   ");
			 System.out.print(rs.getDouble(3)+"   ");
			 System.out.println(rs.getLong(4)+"   ");

		 }
		ps.close();
		conn.close();
	}
	
	



}
