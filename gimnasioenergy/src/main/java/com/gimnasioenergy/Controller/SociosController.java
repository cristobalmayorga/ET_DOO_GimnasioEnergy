package com.gimnasioenergy.Controller;

import java.sql.SQLException;
import java.util.ArrayList;

import com.gimnasioenergy.Modelo.Socio;
import com.gimnasioenergy.Repository.SociosGestion;

public class SociosController
{
    private SociosGestion gestion = new SociosGestion();

    public ArrayList<String> ChkSocioValidoAgregar(String rut, String nombre, String correo) throws SQLException
    {
        ArrayList<String> errores = new ArrayList<>();

        if (rut == null || rut.isBlank() || rut.length() > 10)
        {
            errores.add("El rut no puede estar vacio y su tamaño no puede ser mayor a 10 caracteres");
        }

        if (nombre == null || nombre.isBlank() || nombre.length() > 50)
        {
            errores.add("El nombre no puede estar vacio y su tamaño no puede ser mayor a 50 caracteres");
        }

        if (correo == null || correo.isBlank() || correo.length() > 100)
        {
            errores.add("El correo no puede estar vacio y su tamaño no puede ser mayor a 100 caracteres");
        }

        if (!errores.isEmpty())
        {
            return errores;
        }

        if (gestion.atraparUniqueRut(rut))
        {
            errores.add("El rut introducido ya se encuentra registrado");
        }

        if (gestion.atraparUniqueCorreo(correo))
        {
            errores.add("El correo introducido ya se encuentra registrado");
        }

        return errores;
    }

    public ArrayList<String> ChkSocioValidoActualizar(String rut, String nombre, String correo) throws SQLException
    {
        ArrayList<String> errores = new ArrayList<>();

        if (rut == null || rut.isBlank() || rut.length() > 9)
        {
            errores.add("El rut no puede estar vacio y su tamaño no puede ser mayor a 9 caracteres");
        }

        if (nombre == null || nombre.isBlank() || nombre.length() > 50)
        {
            errores.add("El nombre no puede estar vacio y su tamaño no puede ser mayor a 50 caracteres");
        }

        if (correo == null || correo.isBlank() || correo.length() > 100)
        {
            errores.add("El correo no puede estar vacio y su tamaño no puede ser mayor a 100 caracteres");
        }

        return errores;
    }

    public ArrayList<String> guardar(Socio socio) throws SQLException
    {
        ArrayList<String> errores = ChkSocioValidoAgregar(
            socio.getRut(),
            socio.getNombre(),
            socio.getCorreo()
        );

        if (!errores.isEmpty())
        {
            return errores;
        }

        if (!gestion.guardar(socio))
        {
            errores.add("No se pudo registrar el socio.");
        }

        return errores;
    }

    public ArrayList<Socio> obtenerTodos() throws SQLException
    {
        return gestion.obtenerTodos();
    }

    public ArrayList<String> actualizar(Socio socio) throws SQLException
    {
        ArrayList<String> errores = ChkSocioValidoActualizar(
            socio.getRut(),
            socio.getNombre(),
            socio.getCorreo()
        );

        if (socio.getId() == null)
        {
            errores.add("Tiene que seleccionar un socio para actualizar");
            return errores;
        }

        if (!errores.isEmpty())
        {
            return errores;
        }

        ArrayList<Socio> lista_socios = gestion.obtenerTodos();

        for (Socio s : lista_socios)
        {
            if (s.getId().equals(socio.getId()))
            {
                continue;
            }

            if (s.getRut().equals(socio.getRut()))
            {
                errores.add("El rut introducido ya se encuentra registrado");
            }

            if (s.getCorreo().equals(socio.getCorreo()))
            {
                errores.add("El correo introducido ya se encuentra registrado");
            }
        }

        if (!errores.isEmpty())
        {
            return errores;
        }

        if (!gestion.actualizar(socio))
        {
            errores.add("No se pudo actualizar el socio.");
        }

        return errores;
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