package Assignment_Day_12;

import java.sql.*;
import java.util.Scanner;

public class Multiple_record {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Scanner sc=new Scanner(System.in);
		
		String url="jdbc:mysql://localhost:3306/userdata";
		String username = "root";
		String password = "root";
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection(url,username,password);
		
		String s="insert into user values(?,?,?,?)";
		
        PreparedStatement ps=con.prepareStatement(s);
        
        System.out.println("How many records you want to insert into tables");
        int n=sc.nextInt();
        
        for(int i=1;i<=n;i++) {
        	
        	 System.out.println("Enter Details of user " + i);

             System.out.print("Enter ID: ");
             int id = sc.nextInt();

             sc.nextLine();

             System.out.print("Enter Name: ");
             String name = sc.nextLine();

             System.out.print("Enter Age: ");
             int age = sc.nextInt();
             
             sc.nextLine();

             System.out.print("Enter Email: ");
             String email = sc.nextLine();

           
             ps.setInt(1, id);
             ps.setString(2, name);
             ps.setInt(3, age);
             ps.setString(4, email);

           
             ps.executeUpdate();
             
             System.out.println("Record Inserted\n");
      
        }
        ps.close();
        con.close();
        sc.close();

	}

}
