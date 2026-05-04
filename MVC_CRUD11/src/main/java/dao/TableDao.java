package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import model.Table;

public class TableDao {

	Connection cn = null;
	public TableDao() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/28aug_2025_java","root","B8214368");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	public int addTable(Table td) {
		int i =0;
			try {
				PreparedStatement ps = cn.prepareStatement("insert into student value(?,?,?,?)");
				ps.setInt(1, 0);
				ps.setString(2, td.getName());
				ps.setString(3, td.getEmail());
				ps.setString(4, td.getPhone());
			
				i = ps.executeUpdate();
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		
		return i;	
	}
}
