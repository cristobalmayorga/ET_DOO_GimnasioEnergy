package com.gimnasioenergy.DAO;

import com.gimnasioenergy.Modelo.Membresia;
import java.util.ArrayList;

public interface MembresiaDAO
{
    public boolean guardar(Membresia membresia);

    public ArrayList<Membresia> obtenerTodos();

    public boolean actualizar(Membresia membresia);

    public boolean eliminar(Integer id);
}