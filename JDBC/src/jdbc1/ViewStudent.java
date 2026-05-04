package jdbc1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ViewStudent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded!");
			
			String url = "jdbc:mysql://localhost:3306/28aug_2025_java";
			String username = "root";
			String password = "B8214368";
			
			Connection cn = DriverManager.getConnection(url,username,password);
			System.out.println("Connection Established");
			
			Statement st = cn.createStatement();
			ResultSet rs = st.executeQuery("select*from student");
	
			
			
			while(rs.next())
			{
				int id = rs.getInt("id");
				String name = rs.getString("name");
				String email = rs.getNString("email");
				
				System.out.println(id+" "+name+" "+email);
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	
}
