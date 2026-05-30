package Assignment_Day_12;

import java.sql.*;
import java.util.Scanner;



public class ID_password {
	
	public static void main(String args[]) throws SQLException, ClassNotFoundException {
		
		Scanner sc= new Scanner(System.in);
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/userdata","root","root");
		System.out.println("Connection created");
		
		
		System.out.println("\nLOGIN");
		System.out.print("Username: ");
		String user=sc.nextLine();
		
		System.out.print("Password: ");
		String pass=sc.nextLine();
		
		String s="select * from login where username=? and password=?";
		
		PreparedStatement ps=con.prepareStatement(s);
		
		ps.setString(1,user);
		ps.setString(2, pass);
		
		
		ResultSet rs=ps.executeQuery();
		if(rs.next()) {
			System.out.println("\nLogin Successfull");
		}
		else
			System.out.println("\nInvalid username or password");
		ps.close();
		con.close();
		sc.close();
	}
	
	
	
	

}
