package jdbc1;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class collableStatement {
		public static void main(String[] args) {
			
			try {
				
				Class.forName("com.mysql.cj.jdbc.Driver");
				System.out.println("Driver loeded");
				
				
				Connection cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/28aug_2025_java","root","B8214368");
				System.out.println("connection successfull establiesh");
				
				CallableStatement cb = cn.prepareCall("call stdl()");
				
				ResultSet rs = cb.executeQuery();
				while (rs.next()) {
					System.out.println(rs.getInt(1)+" "+rs.getString(2)+ " "+rs.getString(3));
				}
				
				
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
}
