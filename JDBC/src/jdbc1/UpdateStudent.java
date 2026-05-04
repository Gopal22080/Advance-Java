package jdbc1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class UpdateStudent {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter id :");
		int id = sc.nextInt();
		
		System.out.println("Enter name :");
		String name = sc.next();
		
		System.out.println("Enter email :");
		String email = sc.next();
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loeded");
			Connection cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/28aug_2025_java","root","B8214368");
			System.out.println("connection successfull establiesh");
			
			Statement st = cn.createStatement();
			
			int i = st.executeUpdate("update student set name='"+name+"',email='"+email+"'where id ="+id);
			if(i>0) {
				System.out.println("Student Update");
			}
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}

}
