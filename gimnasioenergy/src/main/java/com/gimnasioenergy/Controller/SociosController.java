package com.gimnasioenergy.Controller;

import java.sql.SQLException;
import java.util.ArrayList;

import com.gimnasioenergy.Modelo.Socio;
import com.gimnasioenergy.Repository.SociosGestion;

public class SociosController
{
    private SociosGestion gestion = new SociosGestion();

    public boolean ChkSocioValido(String rut, String nombre, String correo)
    {
        if (rut == null || rut.isBlank() || rut.length() > 10)
        {
            return false;
        }

        if (nombre == null || nombre.isBlank() || nombre.length() > 50)
        {
            return false;
        }

        if (correo == null || correo.isBlank() || correo.length() > 100)
        {
            return false;
        }

        return true;
    }

    public boolean guardar(Socio socio) throws SQLException
    {
        if (!ChkSocioValido(socio.getRut(), socio.getNombre(), socio.getCorreo()))
        {
            return false;
        }

        return gestion.guardar(socio);
    }

    public ArrayList<Socio> obtenerTodos() throws SQLException
    {
        return gestion.obtenerTodos();
    }

    public boolean actualizar(Socio socio) throws SQLException
    {
        if (socio.getId() == null)
        {
            return false;
        }

        if (!ChkSocioValido(socio.getRut(), socio.getNombre(), socio.getCorreo()))
        {
            return false;
        }

        return gestion.actualizar(socio);
    }

    public boolean eliminar(Integer id) throws SQLException
    {
        if (id == null)
        {
            return false;
        }

        return gestion.eliminar(id);
    }
}