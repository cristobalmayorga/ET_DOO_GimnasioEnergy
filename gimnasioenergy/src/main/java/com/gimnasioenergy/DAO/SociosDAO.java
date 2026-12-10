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

    public boolean addSocio(Socio socio) throws SQLException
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
    }

    public ArrayList<Socio> getAllSocios() throws SQLException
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

    public boolean actualizarSocio(Socio socio) throws SQLException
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
    }

    public boolean eliminarSocio(Integer id_db) throws SQLException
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
    }
}