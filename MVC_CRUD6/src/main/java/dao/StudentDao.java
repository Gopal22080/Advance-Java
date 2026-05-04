package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.student6;

public class StudentDao {

	Connection cn = null;
	public StudentDao() {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			cn= DriverManager.getConnection("jdbc:mysql://localhost:3306/schooldetail","root","B8214368");
			
			
//			  Class.forName("com.mysql.cj.jdbc.Driver");
//	            cn = DriverManager.getConnection(
//	                "jdbc:mysql://localhost:3306/schooldetail",
//	                "root",
//	                "B8214368"
//	            );
//			
			
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public int addStudent(student6 st) {
		int i = 0;
		
		try {
			PreparedStatement ps = cn.prepareStatement("insert into studentdetail(name, age) values (?, ?)");
			
//			 PreparedStatement ps = cn.prepareStatement(
//		                "insert into studentdetail(name, age) values (?, ?)"
//		            );

		//	ps.setInt(1, 0);
			ps.setString(1, st.getName());
			ps.setInt(2, Integer.parseInt(st.getAge()));
			
			i=ps.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return i;
		
	}
	public ArrayList<student6> viewStudent() {
		ArrayList<student6> al = new ArrayList<student6>();
		try {
			PreparedStatement ps= cn.prepareStatement("select * from studentdetail");
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				student6 st = new student6();
				//st.setId(rs.getInt(1));
				st.setName(rs.getString("name"));
				st.setAge(rs.getString("age"));
				al.add(st);
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return al;
	}
	
	
}
