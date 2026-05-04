package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.user;

public class UserDao {
	Connection cn = null;
	public UserDao() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/28aug_2025_java","root","B8214368");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	public int addUser(user us) {
		int i =0;
		try {
			
			
			PreparedStatement ps = cn.prepareStatement("insert into user values(?,?,?,?,?,?,?,?)");
	ps.setInt(	1, 0);
	ps.setString(2, us.getName());
	ps.setString(3, us.getEmail());
	ps.setString(4, us.getPass());
	ps.setString(5, us.getGender());
	ps.setString(6, us.getLang());
	ps.setString(7, us.getCountry());
	ps.setString(8, us.getAddress());
	
	i = ps.executeUpdate();
	
	
	
	
	
	
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return i;
	}
	
	// Email check Karva mate 
	//01
	public boolean isEmailExists(String email) {
		boolean b = false;
		
		try {
			
			
			PreparedStatement ps = cn.prepareStatement("select * from user where email=?");
		ps.setString(1, email);
		
		ResultSet rs = ps.executeQuery();
		//02 aagar email hoga tooh kuch Deta aayega and aagar nahii hoga tooh kuch nahiii aayega
		if(rs.next()) {
			b = true;
		}
		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}//email hoga toh yaha pe aayega
		
		return b;
		
	}

	public user loginCheck(user u) {
		
		user User = null;
//		User.setEmail("email");
//		User.setPass("pass");

		try {
			
			
			PreparedStatement ps = cn.prepareStatement("select * from user where email=? and pass=?");
		ps.setString(1, u.getEmail());
		ps.setString(2, u.getPass());
		
		ResultSet rs = ps.executeQuery();
		while(rs.next()) {
			User = new user();
			User.setId(rs.getInt(1));
			User.setName(rs.getString(2));
			User.setEmail(rs.getString(3));
			User.setPass(rs.getString(4));
			User.setGender(rs.getString(5));
			User.setLang(rs.getString(6));
			User.setCountry(rs.getString(7));
			User.setAddress(rs.getString(8));
			
		
		}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return User;
	}
}


