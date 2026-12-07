package com.gimnasioenergy.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

import com.gimnasioenergy.ConexionDB.ConexionDB;
import com.gimnasioenergy.Modelo.Socio;

public class SociosDAO 
{
    ConexionDB cDB = new ConexionDB();

    public ArrayList<String> addSocio(Socio socio) throws SQLException
    {   
        ArrayList<String> errores = new ArrayList<>();

        final String sql_statement = "insert into socios(rut, nombre, correo) values (?, ?, ?)";

        Connection con = cDB.getConnection();

        if (con == null)
        {
            return null;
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

            return errores;
        } 
        catch (SQLException sqlError) 
        {
            if (sqlError.getErrorCode() == 1)
            {   
                String error = sqlError.getMessage().toLowerCase();

                if (error.contains("uq_socios_rut"))
                {
                    errores.add("El rut introducido se encuentra registrado.");
                }
                else if (error.contains("uq_socios_correo"))
                {
                    errores.add("El correo introducido se encuentra registrado");
                }

                return errores;
            }

            return errores;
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
}
