package Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import Model.StudentModel;

public class Studentdao {
	Connection cn = null;
	public Studentdao() {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/college","root","B8214368");
			
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	public int addStudent(StudentModel sm) {
		int i = 0;
		
		try {
			PreparedStatement ps = cn.prepareStatement("insert into bca values(?,?,?,?,?)");
			ps.setInt(1, 0);
			ps.setString(2, sm.getName());
			ps.setString(3, sm.getEmail());
			ps.setString(4, sm.getCgpa());
			ps.setString(5, sm.getAge());
			
			i = ps.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
		return i;
	}

	public ArrayList<StudentModel> viewStudent() {

		ArrayList<StudentModel> al = new ArrayList<StudentModel>();
		
		try {
			PreparedStatement ps = cn.prepareStatement("select * from bca");
			ResultSet rs = ps.executeQuery(); // fire
			
			while(rs.next()) {
				
				StudentModel sm = new StudentModel();
				sm.setId(rs.getInt(1));
				sm.setName(rs.getString(2));
				sm.setEmail(rs.getString(3));
				sm.setCgpa(rs.getString(4));
				sm.setAge(rs.getString(5));
				
				al.add(sm);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		 return al;
	
	}

}
