package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Req;

public class reqDao {
Connection cn = null;

	public reqDao() {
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
	
	public int addReq(Req re) {
		int i =0;
		
		try {
			PreparedStatement ps = cn.prepareStatement("insert into student value(?,?,?,?)");
			ps.setInt(1, 0);
			ps.setString(2, re.getName());
			ps.setString(3, re.getEmail());
			ps.setString(4, re.getPhone());
			
			i = ps.executeUpdate();
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return i;
	}
	
	
	public ArrayList<Req> viewReq() {
		ArrayList<Req> al = new ArrayList<Req>();
			try {
				PreparedStatement ps= cn.prepareStatement("select * from student");
				ResultSet rs = ps.executeQuery();
				while(rs.next()) {
					Req re = new Req();
					re.setId(rs.getInt(1));
					re.setName(rs.getString(2));
					re.setEmail(rs.getString(3));
					re.setPhone(rs.getString(4));
					al.add(re);
					
				}
			
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return al;		
	}

	public int deleteReq(int id) {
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

