package dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.index;

public class indexDao {
	Connection cn = null;
	public indexDao() {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			 cn = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/28aug_2025_java",
					"root",
					"B8214368"
					);
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public int addIndex(index in) {
		// TODO Auto-generated method stub
	int i = 0;
		try {
			PreparedStatement ps = cn.prepareStatement("insert into product values(?,?,?)");
			ps.setInt(1, 0);
			ps.setString(2, in.getName());
			ps.setString(3, in.getEmail());
			
			i = ps.executeUpdate();
		
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return i;
	}

	public ArrayList<index> viewIndex() {
		
		ArrayList<index> al = new ArrayList<index>();
		
		try {
			PreparedStatement ps = cn.prepareStatement("select * from product");
		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
			index in = new index();
			in.setId(rs.getInt(1));
			in.setName(rs.getString(2));
			in.setEmail(rs.getString(3));
			
			al.add(in);
		}
		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	return al;
	}
}
