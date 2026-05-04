package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.student5;

public class studentDao5 {
	
	Connection cn = null;
	public studentDao5() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//System.out.println("driver loded Successfully");
			cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/28aug_2025_java","root","B8214368");
			//System.out.println("Connection Success fully");
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public int addStudent5(student5 st) {
		int i=0;
		try {
			PreparedStatement ps = cn.prepareStatement("insert into student value(?,?,?,?)");
			ps.setInt(1, 0);
			ps.setString(2, st.getName());
			ps.setString(3, st.getEmail());
			ps.setString(4, st.getPhone());
			
			i=ps.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return i;
		
	}
	
	public ArrayList<student5> viewStudent() {
		ArrayList<student5> al = new ArrayList<student5>();
		try {
			PreparedStatement ps= cn.prepareStatement("select * from student");
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				student5 st = new student5();
				st.setId(rs.getInt(1));
				st.setName(rs.getString(2));
				st.setEmail(rs.getString(3));
				st.setPhone(rs.getString(4));
				al.add(st);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return al;
		
	}
	public int deleteStudent(int id) {
		// TODO Auto-generated method stub
		int i = 0;
		try {
			
			PreparedStatement ps = cn.prepareStatement("delete from student where id=?");
		ps.setInt(1, id);
		i = ps.executeUpdate();
		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		
		
		return i;
	}
}
