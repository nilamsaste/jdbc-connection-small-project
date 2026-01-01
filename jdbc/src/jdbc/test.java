package jdbc;

import java.beans.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class test {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("localhost:1010/test","root","root");
			
			String sql="insert into student values(1,'xyz','pune')";
			
			statement smt=con.createStatement();
			smt.execute(sql);
			
	}

}
