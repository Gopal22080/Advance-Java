package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import model.product;

public class productdao {
	
	Connection cn=null;
public productdao() {
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/28aug_2025_java","root","B8214368");
		
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}

	public int addProduct(product p) {
		int i=0;
		try {
			PreparedStatement ps = cn.prepareStatement("insert into product value (?,?,?)");
			ps.setInt(1, 0);
			ps.setString(2, p.getName());
			ps.setString(3, p.getEmail());
			
			i = ps.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return 0;
		
	}
	
}
