package com.gimnasioenergy.Repository;

import java.sql.SQLException;
import java.util.ArrayList;

import com.gimnasioenergy.DAO.SociosDAO;
import com.gimnasioenergy.DAO.SociosDAOinterface;
import com.gimnasioenergy.Modelo.Socio;

public class SociosGestion
{
    private SociosDAOinterface dao = new SociosDAO();

    public boolean guardar(Socio socio) throws SQLException
    {
        return dao.guardar(socio);
    }

    public ArrayList<Socio> obtenerTodos() throws SQLException
    {
        return dao.obtenerTodos();
    }

    public boolean actualizar(Socio socio) throws SQLException
    {
        return dao.actualizar(socio);
    }

    public boolean eliminar(Integer id) throws SQLException
    {
        return dao.eliminar(id);
    }

    public Integer obtenerIdActual() throws SQLException
    {
        return dao.obtenerIdActual();
    }

    public boolean atraparUniqueRut(String rut) throws SQLException
    {
        return dao.atraparUniqueRut(rut);
    }

    public boolean atraparUniqueCorreo(String correo) throws SQLException
    {
        return dao.atraparUniqueCorreo(correo);
    }

}
