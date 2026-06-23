package in.kce.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {


	public static Connection getConnection() {


		try {


			Class.forName("oracle.jdbc.OracleDriver");


			String url =
			"jdbc:oracle:thin:@172.16.100.12:1521:orcl";


			String user =
			"p717824245";


			String pass =
			"p717824245";


			Connection connection =
			DriverManager.getConnection(url,user,pass);


			System.out.println("Oracle Connected");


			return connection;


		}
		catch(Exception e) {

			e.printStackTrace();

		}


		return null;

	}

}