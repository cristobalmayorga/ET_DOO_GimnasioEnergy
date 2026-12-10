package com.gimnasioenergy.Repository;

import java.sql.SQLException;
import java.util.ArrayList;

import com.gimnasioenergy.DAO.SociosDAO;
import com.gimnasioenergy.Modelo.Socio;

public class SociosGestion
{
    private SociosDAO dao = new SociosDAO();

    public boolean guardar(Socio socio) throws SQLException
    {
        return dao.addSocio(socio);
    }

    public ArrayList<Socio> obtenerTodos() throws SQLException
    {
        return dao.getAllSocios();
    }

    public boolean actualizar(Socio socio) throws SQLException
    {
        return dao.actualizarSocio(socio);
    }

    public boolean eliminar(Integer id) throws SQLException
    {
        return dao.eliminarSocio(id);
    }
}
