package com.gimnasioenergy.Repository;

import com.gimnasioenergy.DAO.MembresiaDAO;
import com.gimnasioenergy.DAO.MembresiaDAOoracle;
import com.gimnasioenergy.Modelo.Membresia;

import java.util.ArrayList;

public class MembresiaGestion
{
    private MembresiaDAO dao = new MembresiaDAOoracle();

    public boolean guardar(Membresia membresia)
    {
        return dao.guardar(membresia);
    }

    public ArrayList<Membresia> obtenerTodos()
    {
        return dao.obtenerTodos();
    }

    public boolean actualizar(Membresia membresia)
    {
        return dao.actualizar(membresia);
    }

    public boolean eliminar(Integer id)
    {
        return dao.eliminar(id);
    }
}