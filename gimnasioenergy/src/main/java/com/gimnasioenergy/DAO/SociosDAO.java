package com.gimnasioenergy.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.gimnasioenergy.ConexionDB.ConexionDB;
import com.gimnasioenergy.Modelo.Socio;

public class SociosDAO 
{
    ConexionDB cDB = new ConexionDB();

    public boolean addSocio(Socio socio) throws SQLException
    {   

        final String sql_statement = "insert into socios(rut, nombre, correo) values (?, ?, ?)";

        Connection con = cDB.getConnection();

        if (con == null)
        {
            return false;
        }

        String rut = socio.getRut();
        String nombre = socio.getNombre();
        String correo = socio.getCorreo();

        try 
        (
            PreparedStatement ps = con.prepareStatement(sql_statement);
        ) 
        {
            ps.setString(1, rut);
            ps.setString(2, nombre);
            ps.setString(3, correo);

            ps.executeUpdate();

            return true;
        } 
        catch (SQLException sqlError) 
        {
            System.out.println("Error dentro de SociosDAO en addSocio: " + sqlError.getMessage());
            return false;
        }
    }
    
    public ArrayList<Socio> getAllSocios() throws SQLException
    {
        Connection con = cDB.getConnection();

        ArrayList<Socio> lista_socios = new ArrayList<>();

        final String sql_statement = "select * from socios order by id asc";

        if (con == null)
        {
            return null;
        }

        Integer id;
        String rut;
        String nombre;
        String correo;

        try 
        (
            PreparedStatement ps = con.prepareStatement(sql_statement);
            ResultSet rs = ps.executeQuery();
        ) 
        {
            while (rs.next())
            {
                id = rs.getInt(1);
                rut = rs.getString(2);
                nombre = rs.getString(3);
                correo = rs.getString(4);

                Socio s = new Socio(id, rut, nombre, correo);

                lista_socios.add(s);

            }

            return lista_socios;
        } 
        catch (SQLException sqlException) 
        {
            System.out.println("Error dentro de SociosDAO en getAllSocios: " + sqlException.getMessage());
            return null;
        }


    }
    
    public void eliminarSocio(Integer id_db) throws SQLException
    {

        Connection con = cDB.getConnection();

        final String sql_statement = "delete from socios where id = ?";

        if (con == null)
        {
            return;
        }

        try 
        (
            PreparedStatement ps = con.prepareStatement(sql_statement);
        ) 
        {
            ps.setInt(1, id_db);
            ps.executeUpdate();
        } 
        catch (Exception e) 
        {
            return;
        }
    }

    public Integer obtenerSiguienteID() throws SQLException
    {
        Connection con = cDB.getConnection();

        final String sql_statement = "select nvl(max(id), 0) + 1 from socios";
        if (con == null)
        {
            return -1;
        }

        Integer id;

        try 
        (
            PreparedStatement ps = con.prepareStatement(sql_statement);
            ResultSet rs = ps.executeQuery();

        ) 
        {
            rs.next();
            id = rs.getInt(1);

            return id;
            
        } 
        catch (SQLException sqlError) 
        {
            System.out.println("Error dentro de SociosDAO en obtenerSiguienteID: " + sqlError.getMessage());
            return -1;
        }
    }
}
