package com.gimnasioenergy.ConexionDB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB 
{
    
    private final String USER = "desarrollador_hogarYA";

    private final String CONTRA = "123456";

    private final String URL = "jdbc:oracle:thin:@localhost:1521/FREEPDB1";

    public Connection getConnection() throws SQLException
    {
        try 
        {
            Connection con = DriverManager.getConnection(URL, USER, CONTRA);
            return con;
        } 
        catch (SQLException SQLexception) 
        {
            System.out.println("Error dentro de ConexionDB: " + SQLexception.getMessage());
            return null;
        }
        
    }

    public static void main(String[] args) throws SQLException
    {
        ConexionDB cDB = new ConexionDB();

        cDB.getConnection();
    }
}
