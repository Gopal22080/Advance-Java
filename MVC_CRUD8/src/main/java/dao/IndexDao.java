package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Index;

public class IndexDao {
	Connection cn = null;

	public IndexDao() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			cn = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/"
					+ "28aug_2025_java",
					"root",
					"B8214368"
					);
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public int addIndex(Index in) {
		int i=0;
		
		try {
			PreparedStatement ps = cn.prepareStatement("insert into student values(?,?,?,?)");
			ps.setInt(1, 0);
			ps.setString(2, in.getName());
			ps.setString(3, in.getEmail());
			ps.setString(4, in.getPhone());

			i = ps.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return i;
		
	}
	
	public ArrayList<Index> viewIndex() {
		ArrayList<Index> al = new ArrayList<Index>();
		try {
			PreparedStatement ps = cn.prepareStatement("select * from student");
			
			
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				Index in = new Index();
				in.setId(rs.getInt(1));
				in.setName(rs.getString(2));
				in.setEmail(rs.getString(3));
				in.setPhone(rs.getString(4));
				al.add(in);
			
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return al;
	}

	public int deleteIndex(int id) {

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
