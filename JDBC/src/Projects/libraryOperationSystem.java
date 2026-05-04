package Projects;

import java.sql.Connection; 
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class libraryOperationSystem {

	
	//1.connection ne global kairu
	Connection cn = null;
	
	
	//Library Operation ka constructor banaivu 
	// Pacchi ee ma connection add kairu...........
	public libraryOperationSystem() {
		// TODO Auto-generated constructor stub
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			//Driver Loaded 
			
			 cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/28aug_2025_java","root","B8214368");
													//aa ma je exception aaivu eene [catch]=maaj add karu didhu......
					
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}
	}
	
	
	
	Scanner sc = new Scanner(System.in);
	//functions
	public void addBook(){
		System.out.println("Enter Book name :");
		String name = sc.next();
		
		System.out.println("Enter QTY :");
		int qty = sc.nextInt();
				
		//2 SQL query pella thi j compile karva mate..(???)-Deta store karva mate...
	try {
		
		PreparedStatement ps1 = cn.prepareStatement("Select * from library where name = ?");
		ps1.setString(1, name);
		ResultSet rs = ps1.executeQuery();
		if(rs.next()) {
			System.out.println("Book already exist!!!");
		}
		else {
		
		PreparedStatement ps = cn.prepareStatement("Insert into library Values(?,?,?)");
										//3error ma try catch lidhu......
		ps.setInt(1, 0);
		ps.setString(2, name);
		ps.setInt(3, qty);
		
		int i = ps.executeUpdate();
		if(i>0) {
			System.out.println("Book inserted!!!");
		}
	}
		
} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
		
		
	}
	
	public void viewBook() {
		
		try {
			PreparedStatement ps = cn.prepareStatement("select * from library");
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public void deleteBook(){
			System.out.println("Enter Book name ");
			String name = sc.next();
			
			try {
				PreparedStatement ps = cn.prepareStatement("delete from library where name = ?");
				ps.setString(1, name);
				
				int i = ps.executeUpdate();
				if(i>0) {
					System.out.println("Book Deleted!");
				}
				else {
					System.out.println("Book not found");
				}
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				System.out.println("Book not found");
				
			}
		
	}
	public void issueBook() {
		System.out.println("Enter Book name");
		String name = sc.next();
		
		try {
			PreparedStatement ps = cn.prepareStatement("select * from library where name = ?");
			ps.setString(1, name);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				int qty= rs.getInt(3);
				if (qty<=0){
					System.out.println("Book not available at this time!!!");
				}
				else {
					qty--;
					PreparedStatement ps1 = cn.prepareStatement("update library  set qty = ? where name = ?");
					ps1.setInt(1, qty);
					ps1.setString(2, name);
				int i = ps1.executeUpdate();
				if(i>0) {
					System.out.println("Book Issued!!!");
				}
					
				}
			}
			else {
				System.out.println("Book not available ");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
	
