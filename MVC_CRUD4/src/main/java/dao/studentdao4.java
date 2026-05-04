package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.student4;

public class studentdao4 {

    Connection cn = null;

    public studentdao4() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/schooldetail",
                "root",
                "B8214368"
            );
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    public int addStudentDetail(student4 st) {

        int i = 0;

        try {
            PreparedStatement ps = cn.prepareStatement(
                "insert into studentdetail values (?,?,?)"
            );
            ps.setInt(1, 0);
            ps.setString(2, st.getName());
            ps.setInt(3, Integer.parseInt(st.getAge()));

            i = ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }
    
    public ArrayList<student4> ViewStudent() {
    	ArrayList<student4> al = new ArrayList<student4>();
    	try {
			PreparedStatement ps = cn.prepareStatement("select * from studentdetail");
			ResultSet rs = ps.executeQuery();
			System.out.println("ViewStudent method called");

			while(rs.next()) {
				student4 st = new student4();
				st.setId(rs.getInt(1));
				st.setName(rs.getString(2));
				st.setAge(rs.getString(3));
				al.add(st);
				/*
				 * System.out.println(rs.getString("name"));//
				 */	
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	 return al;
    }
    
    public int deleteStudent(int id) {
    	int i = 0;
    	
    	try {
			PreparedStatement ps = cn.prepareStatement("delete from studentdetail where id=?");
			ps.setInt(1, id);
			i=ps.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return i;
    	
    }
   
}
