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
    private ConexionDB cDB = new ConexionDB();

    public boolean guardar(Socio socio) throws SQLException
    {
        String sql = "INSERT INTO socios (rut, nombre, correo) VALUES (?, ?, ?)";

        try (Connection con = cDB.getConnection())
        {
            if (con == null)
            {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql))
            {
                ps.setString(1, socio.getRut());
                ps.setString(2, socio.getNombre());
                ps.setString(3, socio.getCorreo());

                ps.executeUpdate();

                return true;
            }
            catch(SQLException sqlError)
            {
                System.out.println("Error dentro de SociosDAO - guardar: " + sqlError.getMessage());
                return false;
            }
        }
    }

    public ArrayList<Socio> obtenerTodos() throws SQLException
    {
        ArrayList<Socio> lista_socios = new ArrayList<>();

        String sql = "SELECT * FROM socios ORDER BY id ASC";

        try (Connection con = cDB.getConnection())
        {
            if (con == null)
            {
                throw new SQLException("No se pudo conectar a Oracle.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery())
            {
                while (rs.next())
                {
                    Socio socio = new Socio(
                        rs.getInt("id"),
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("correo")
                    );

                    lista_socios.add(socio);
                }
            }
        }

        return lista_socios;
    }

    public boolean actualizar(Socio socio) throws SQLException
    {
        String sql = "update socios set rut = ?, nombre = ?, correo = ? where id = ?";

        try (Connection con = cDB.getConnection())
        {
            if (con == null)
            {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql))
            {
                ps.setString(1, socio.getRut());
                ps.setString(2, socio.getNombre());
                ps.setString(3, socio.getCorreo());
                ps.setInt(4, socio.getId());

                return ps.executeUpdate() > 0;
            }
            catch(SQLException sqlError)
            {
                System.out.println("Error dentro de SociosDAO - actualizarSocio: " + sqlError.getMessage());
                return false;
            }
        }

    }

    public boolean eliminar(Integer id_db) throws SQLException
    {
        String sql = "delete from socios where id = ?";

        try (Connection con = cDB.getConnection())
        {
            if (con == null)
            {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql))
            {
                ps.setInt(1, id_db);

                return ps.executeUpdate() > 0;
            }
            catch(SQLException sqlError)
            {
                System.out.println("Error dentro de SociosDAO - delete: " + sqlError.getMessage());
                return false;
            }
        }
    }

    public Integer obtenerIdActual() throws SQLException
    {
        final String sql_statement = "select nvl(max(id), 0) from socios";

        Connection con = cDB.getConnection();

        Integer id;

        if (con == null)
        {
            return -1;
        }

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
            System.out.println("Error dentro de SociosDAO - obtenerSiguienteID: " + sqlError.getMessage());
            return -1;
        }
    }

    public boolean atraparUniqueRut(String rut) throws SQLException
    {
        Connection con = cDB.getConnection();

        final String sql_statement = "select\r\n" + //
                                     "s.rut as rut\r\n" + //
                                     "from socios s\r\n" + //
                                     "where rut = ?";

        String rut_consulta;

        if (con == null)
        {
            return false;
        }

        try 
        (
            PreparedStatement ps = con.prepareStatement(sql_statement);
        ) 
        {
            ps.setString(1, rut);

            try 
            (
                ResultSet rs = ps.executeQuery();
            ) 
            {
                boolean resultado = rs.next();

                if (resultado == true)
                {
                    System.out.println("El rut ya esta ocupado");
                }
                else
                {
                    System.out.println("El rut no esta ocupado");
                }
                return resultado;
            }   
            catch (SQLException sqlError) 
            {
                System.out.println("Errror dentro de SociosDAO - atraparUniqueRut: " + sqlError.getMessage());
                return false;
            }
        } 
        catch (SQLException sqlError) 
        {
            System.out.println("Errror dentro de SociosDAO - atraparUniqueRut: " + sqlError.getMessage());
            return false;
        }
    }

    public boolean atraparUniqueCorreo(String correo)
    {
        final String sql_statement = "select s.correo from socios s where s.correo = ?";

        try (Connection con = cDB.getConnection())
        {
            if (con == null)
            {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql_statement))
            {
                ps.setString(1, correo);

                try (ResultSet rs = ps.executeQuery())
                {
                    boolean resultado = rs.next();

                    if (resultado)
                    {
                        System.out.println("El correo ya esta ocupado");
                    }
                    else
                    {
                        System.out.println("El correo no esta ocupado");
                    }

                    return resultado;
                }
            }
        }
        catch (SQLException sqlError)
        {
            System.out.println("Error dentro de SociosDAO - atraparUniqueCorreo: " + sqlError.getMessage());
            return false;
        }
    }

}