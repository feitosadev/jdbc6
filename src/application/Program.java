package application;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import db.DB;
import db.DbException;

public class Program {

	public static void main(String[] args) {
		
		Connection connection = null;
		Statement statement = null;
		
		try {
			connection = DB.getConnection();
			connection.setAutoCommit(false);
			statement = connection.createStatement();
			
			int rows1 = statement.executeUpdate("UPDATE seller SET BaseSalary = 2090 WHERE DepartmentId = 1");
			/*
			int  x = 1;
			if(x < 2) {
				throw new SQLException("Falso erro.");
			}
			*/
			int rows2 = statement.executeUpdate("UPDATE seller SET BaseSalary = 3090 WHERE DepartmentId = 2");
			
			connection.commit();
			
			System.out.println("Rows 1: "+ rows1);
			System.out.println("Rows 2: "+ rows2);
			
		} catch (SQLException e) {
			try {
				connection.rollback();
				throw new DbException("Transação voltou. Causado por: " + e.getMessage());
			} catch (SQLException e1) {
				throw new DbException("Erro ao tentar desfazer transação. Causado por: "+e1.getMessage());
			}
		}finally {
			DB.closeStatement(statement);
			DB.closeConnection();
		}
	}
}