package dao;

import java.net.Authenticator.RequestorType;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;

import dto.MVCBoardDTO;
import jakarta.servlet.http.HttpServletResponse;
import utils.JSFunction;

public class DBConnPool {
	protected Connection conn=null;
	protected Statement stmt=null;
	protected PreparedStatement ps=null;
	protected ResultSet rs=null;
	
	public DBConnPool(){
		try {
			Context initContext = new InitialContext();
			Context envContext  = (Context)initContext.lookup("java:/comp/env");
			DataSource ds = (DataSource)envContext.lookup("jdbc/myoracle");
			conn = ds.getConnection();
			System.out.println("DB 연결 성공");
			//etc.
		}catch(Exception ex) {
			System.out.println("DB 연결 실패");
			ex.printStackTrace();
		}
	}
	
	public void close() {
		try {
			if(rs!=null) rs.close();
			if(stmt!=null) stmt.close();
			if(ps!=null) ps.close();
			if(conn!=null) conn.close();
			System.out.println("DB 자원 해제");
		}catch(Exception e) {
			e.printStackTrace();
		
		}
		
		
	}
}
