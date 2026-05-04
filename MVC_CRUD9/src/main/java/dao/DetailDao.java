package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.ModelDetail;

public class DetailDao {
	Connection cn = null;
public DetailDao() {
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/28aug_2025_java","root","B8214368");
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		}
	}

	public int addDetail(ModelDetail md) {
		int i = 0;
		
		try {
			PreparedStatement ps = cn.prepareStatement("insert into student value(?,?,?,?)");
			ps.setInt(1, 0);
			ps.setString(2, md.getName());
			ps.setString(3, md.getEmail());
			ps.setString(4, md.getPhone());
			
			i = ps.executeUpdate();			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return i;
	}
	
	public ArrayList<ModelDetail> viewStudent() {
		ArrayList<ModelDetail> al = new ArrayList<ModelDetail>();
	try {
		PreparedStatement ps = cn.prepareStatement("select * from student");
		ResultSet rs = ps.executeQuery();
		
		while(rs.next()) {
		
			ModelDetail md = new ModelDetail();
		
			//md.getId(ps.setString(0, null))
			//md.getId(rs.setInt(1));
			md.setId(rs.getInt(1));
			md.setName(rs.getString(2));
			md.setEmail(rs.getString(3));
			md.setPhone(rs.getString(4));
			al.add(md);
			
		}
		
		
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}	
	return al;
	}

	public int deleteDetail(int id) {

		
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

