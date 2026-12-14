package com.gimnasioenergy.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.gimnasioenergy.ConexionDB.ConexionDB;
import com.gimnasioenergy.Modelo.Socio;

public class SociosDAO implements SociosDAOinterface
{
    private ConexionDB cDB = new ConexionDB();

    @Override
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

                return ps.executeUpdate() > 0;
            }
        }
        catch (SQLException sqlError)
        {
            System.out.println("Error dentro de SociosDAO - guardar: " + sqlError.getMessage());
            return false;
        }
    }

    @Override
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

    @Override
    public boolean actualizar(Socio socio) throws SQLException
    {
        String sql = "UPDATE socios SET rut = ?, nombre = ?, correo = ? WHERE id = ?";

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
        }
        catch (SQLException sqlError)
        {
            System.out.println("Error dentro de SociosDAO - actualizarSocio: " + sqlError.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(Integer id_db) throws SQLException
    {
        String sql = "DELETE FROM socios WHERE id = ?";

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
        }
        catch (SQLException sqlError)
        {
            System.out.println("Error dentro de SociosDAO - delete: " + sqlError.getMessage());
            return false;
        }
    }

    @Override
    public Integer obtenerIdActual() throws SQLException
    {
        final String sql_statement = "SELECT NVL(MAX(id), 0) FROM socios";

        try (Connection con = cDB.getConnection())
        {
            if (con == null)
            {
                return -1;
            }

            try (PreparedStatement ps = con.prepareStatement(sql_statement);
                 ResultSet rs = ps.executeQuery())
            {
                if (rs.next())
                {
                    return rs.getInt(1);
                }

                return -1;
            }
        }
        catch (SQLException sqlError)
        {
            System.out.println("Error dentro de SociosDAO - obtenerIdActual: " + sqlError.getMessage());
            return -1;
        }
    }

    @Override
    public boolean atraparUniqueRut(String rut) throws SQLException
    {
        final String sql_statement = "SELECT rut FROM socios WHERE rut = ?";

        try (Connection con = cDB.getConnection())
        {
            if (con == null)
            {
                throw new SQLException("No se pudo conectar a Oracle.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql_statement))
            {
                ps.setString(1, rut);

                try (ResultSet rs = ps.executeQuery())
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
            }
        }
    }

    @Override
    public boolean atraparUniqueCorreo(String correo) throws SQLException
    {
        final String sql_statement = "SELECT correo FROM socios WHERE correo = ?";

        try (Connection con = cDB.getConnection())
        {
            if (con == null)
            {
                throw new SQLException("No se pudo conectar a Oracle.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql_statement))
            {
                ps.setString(1, correo);

                try (ResultSet rs = ps.executeQuery())
                {
                    boolean resultado = rs.next();

                    if (resultado == true)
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
    }
}