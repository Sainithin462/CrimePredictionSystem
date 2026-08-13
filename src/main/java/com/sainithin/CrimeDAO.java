package com.sainithin;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class CrimeDAO {
	private static final String url="jdbc:mysql://localhost:3306/crimedb";
	private static final String user="root";
	private static final String pass="Sainithin@2002";
	public static int getCrimeCount(String state, String crimeType)
	{
		int total=0;
		Connection con=null;
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection(url,user, pass);
			
			if(con!=null)
			{
				System.out.println("database connected successfu");
			}
			else
			{
				System.out.println("databse connection failed");
			}
			
			
			String query="SELECT total_cases FROM crime_data WHERE state=? AND crime_type=?";
			
			PreparedStatement ps=con.prepareStatement(query);
			
			ps.setString(1,state);
			ps.setString(2,crimeType);
			
			ResultSet rs= ps.executeQuery();
			
			if(rs.next())
			{
				total=rs.getInt("total_cases");
			}
			
			rs.close();
			ps.close();
			con.close();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return total;
	}
}
