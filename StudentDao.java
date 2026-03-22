package com.qsp.student_management_system.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.qsp.student_management_system.connection.GetConnectionObject;
import com.qsp.student_management_system.entity.Student;

public class StudentDao {
	/*
	 * design a method to insert  data into database.
	 */
	Connection con=GetConnectionObject.getConnection();	
	
	public boolean saveStudent(Student std) {
		
		String insertQuery="insert into student values(?,?,?,?,?)";
		
		try {
			PreparedStatement pstm=con.prepareStatement(insertQuery);
			
			pstm.setInt(1, std.getId());
			pstm.setString(2, std.getName());
			pstm.setInt(3, std.getAge());
			pstm.setString(4, std.getEmail());
			pstm.setString(5, std.getGender());
			
			int row=pstm.executeUpdate();
			return row>0;
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return false;
	}
	
	
	/*
	 * logic to fetch all the records from the table
	 * 
	 */
	
	public List<Student> getAllStudent(){
	String selectQuery="select * from student";
	List<Student> listStd=new ArrayList<Student>();
	
	try {
		PreparedStatement pstm=con.prepareStatement(selectQuery);
		
		ResultSet res=pstm.executeQuery();
		
		while(res.next()) {
			
			int id=res.getInt("id");
			String name=res.getString("name");
			int age=res.getInt("age");
			String email=res.getString("email");
			String gender=res.getString("gender");
			
			
			//bind this individual data into object
			Student std=new Student();
			std.setId(id);
			std.setName(name);
			std.setAge(age);
			std.setEmail(email);
			std.setGender(gender);
			
			
			//we have add this object into list
			listStd.add(std);
			
		}
		
		
	}
	catch(Exception e) {
		
	}
	
	return listStd;
	
}
	/*
	 * design a method to fetch student record  based on sid
	 * 
	 */
	
	public  Student getStudentByID(int id) {
		String sql="select * from student where id=?";
		
		Student std=null;
		
		try {
			PreparedStatement pstm=con.prepareStatement(sql);
			pstm.setInt(1, id);
			
			ResultSet res=pstm.executeQuery();
			
			while(res.next()) {
				
				int sid=res.getInt("id");
				String name=res.getString("name");
				int age=res.getInt("age");
				String email=res.getString("email");
				String gender=res.getString("gender");
				
				
				//bind this individual data into object
				 std=new Student();
				std.setId(sid);
				std.setName(name);
				std.setAge(age);
				std.setEmail(email);
				std.setGender(gender);
				
				
				
			}
		}
		catch(Exception e) {
			
		}
		
		return std;
		
	}
	
	/*
	 * design a method to delete record based on id
	 */
	
	
	
	public boolean deleteStudentById(int id) {
		String deleteQuery="delete from student where id=?";
		
		try {
			PreparedStatement pstm=con.prepareStatement(deleteQuery);
			
			pstm.setInt(1, id);
			
			int row=pstm.executeUpdate();
			
			return row>0;
		}
		
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		return false;
	}
	
	/*
	 * design a method to update student record based on given id
	 */
	
	public boolean updateStudentRecord(int id,String name) {
		
		String updateQuery="update student set name=? where id=?";
		
		try {
			PreparedStatement pstm=con.prepareStatement(updateQuery);
			
			pstm.setInt(2, id);
			pstm.setString(1,name );
			
			int row=pstm.executeUpdate();
			return row>0;
		}catch(SQLException e){
			e.printStackTrace();
		}
		return false;
	}
	
	

}
