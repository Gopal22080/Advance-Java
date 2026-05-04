package jdbc1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class AddStudent {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		
			
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name :");
		String name = sc.next();
		
		System.out.println("Enter Email :");
		String email = sc.next();
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loeded");
			Connection cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/28aug_2025_java","root","B8214368");
			System.out.println("connection successfull establiesh");
			Statement st = cn.createStatement();//Query run karva mate
			
			//Insert Update and delete karva mate (executeUpdate)-noo upayog karay
		int result=	st.executeUpdate("insert into student values(10,'aryan','aryan@gamil.com')");
		System.out.println(result);	
		if(result>0) {
				
				System.out.println("insert succesufully");
			}
			else {
				System.out.println("failed");
			}
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		
		
		
	}

}
