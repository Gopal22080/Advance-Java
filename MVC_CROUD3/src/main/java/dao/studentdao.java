package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.student;

public class studentdao {
	// 4-DATA BASE sathe connection mate == pacchi data base mathi data leva mate new Model banaivuu
	
	Connection cn=null;
	public studentdao(){
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			cn = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/28aug_2025_java","root","B8214368");
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	//9-aahiya add student me object banaivo je ma Student st je model che ene lidhu
	
	public int addStudent2(student st) {
		//12 pacchi aa baddha dataa nee aapde i ma add kairu 
		//ene retuen i;
		//je thii ek pate etle bijji aave em
		int i = 0;
		try {
			//10-student (student.java)data base ma je value che eene aahya leva mate ni query 
			PreparedStatement ps = cn.prepareStatement("insert into student value(?,?,?,?)");
			//11-aa ps ma set karaivu and st je student no data che ene st mathii get karaivu jee
			ps.setInt(1, 0);
			ps.setString(2, st.getName());
			ps.setString(3, st.getEmail());
			ps.setString(4, st.getPhone());
//13-ne pacchi aa i ne lei nee ee jay servlet ma 
			i=ps.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return i;
		
	}
	
	public ArrayList<student> viewStudent() {		
		ArrayList<student> al = new ArrayList<student>();// 0 13 jena mate eeno format laikho and aa al ne returen kairu
		try {//07-ps ma jetlo data HATO EENE select kare eni query
			PreparedStatement ps = cn.prepareStatement("select * from student");
			//08 een ResultSet rs ne store kairu
			ResultSet rs = ps.executeQuery();
			
			//09 student ketla pan hoii sake aa baddha ne stor karva mate while no use kairo ek pate etle ek 
			while (rs.next()) {//0 10-eena ma rs.next kairu
				//0 11- aa baddhu data student st ma thii set karaivu and rs. ma get karaivuu
				student st = new student();
				st.setId(rs.getInt(1));
				st.setName(rs.getString(2));
				st.setEmail(rs.getString(3));
				st.setPhone(rs.getString(4));	
				al.add(st);		// 0 12- and aa multiple data ne store karva mate al Arraylist noo upayod kairoo
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return al;// 0 14 al dairect public ArrayList<student> viewStudent() aahiya pochii giyo
		//0 15 aa badddhu data al arraylist ma toh pochii giyuu and aa baddho data leva mate display.com ma giyo
	}
	
	public int  deleteStudent(int id) {
		int i =0;
		
		try {
			PreparedStatement ps = cn.prepareStatement("delete from student where id=?");
			ps.setInt(1, id);
			i = ps.executeUpdate();
			
			//return i;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return i;
		
		
	}
	
}
