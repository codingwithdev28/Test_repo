package Assignment_Day_12;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class JDBC1 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		
		String url="jdbc:mysql://localhost:3306/userdata";
		String username = "root";
		String password = "root";
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection(url,username,password);
		
		System.out.println("Connection created");
		
		Statement st=con.createStatement();
		
		String s="create table if not exists user(id int,name varchar(20),age int)";
		
		st.executeUpdate(s);
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter id of user: ");
		
		int id=sc.nextInt();
		sc.nextLine();
		
        System.out.print("Enter name of user: ");
		
		String name=sc.nextLine();
		
        System.out.print("Enter age of user: ");
		
		int age=sc.nextInt();
		
		String s2= "insert into user values(?, ?, ?)";
		
		PreparedStatement ps=con.prepareStatement(s2);
		
		ps.setInt(1, id);
		ps.setString(2,name);
		ps.setInt(3, age);
		
		int rows=ps.executeUpdate();
		
		if(rows>0) {
			System.out.println("\nData from users input inserted into tables");
		}
		
		ResultSet rs=st.executeQuery("select * from user");
		
		System.out.println("\nID\tname\tage");
		while(rs.next()) {
			int id1 =rs.getInt("id");
			String name1=rs.getString("name");
			int age1=rs.getInt("age");
			System.out.println(id1+"\t"+name1+"\t"+age1);
		}
		rs.close();
		ps.close();
		st.close();
		con.close();
		sc.close();
		
		
		

	}

}
