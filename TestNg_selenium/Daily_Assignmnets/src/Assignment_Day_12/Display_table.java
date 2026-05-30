package Assignment_Day_12;

import java.sql.*;


public class Display_table {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		String url="jdbc:mysql://localhost:3306/userdata";
		String username = "root";
		String password = "root";
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection(url,username,password);
		
		System.out.println("Connection created");
		
		Statement st=con.createStatement();
		
		ResultSet rs=st.executeQuery("select * from user");
		
		System.out.println("\nID\tName\tAge\tEmail");
		while(rs.next()) {
			int id =rs.getInt("id");
			String name=rs.getString("name");
			int age=rs.getInt("age");
			String email=rs.getString("email");
			
			System.out.println(id+"\t"+name+"\t"+age+"\t"+email);
		}
		rs.close();
		st.close();
		con.close();

		
		
		

	}

}
