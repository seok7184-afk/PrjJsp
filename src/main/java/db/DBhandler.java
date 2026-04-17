package db;

import java.sql.*;

public class DBhandler {
	private String driver = "oracle.jdbc.OracleDriver";
	private String url    = "jdbc:oracle:thin:@127.0.0.1:1521:xe";
	private String dbuid  = "sky";
	private String dbpwd  = "1234";
	
	public  int    addUser(String userid, String username, String email) throws ClassNotFoundException, SQLException {
		Class.forName(driver);
		Connection conn         = DriverManager.getConnection(url, dbuid, dbpwd);
		String     sql          = "";
		sql                    += "INSERT INTO TUSER VALUES(?, ?, ?)";
		PreparedStatement pstmt = conn.prepareStatement(sql);
		
		pstmt.setString(1, userid);
		pstmt.setString(2, username);
		pstmt.setString(3, email);
		
		int aftcnt = pstmt.executeUpdate();
		
		
		pstmt.close();
		conn.close();
		return aftcnt;
	}
}
