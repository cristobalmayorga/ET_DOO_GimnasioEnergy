package com.gimnasioenergy.DAO;

import java.sql.SQLException;
import java.util.ArrayList;

import com.gimnasioenergy.Modelo.Socio;

public interface SociosDAOinterface 
{
    boolean guardar(Socio socio) throws SQLException;

    ArrayList<Socio> obtenerTodos() throws SQLException;

    boolean actualizar(Socio socio) throws SQLException;

    boolean eliminar(Integer id_db) throws SQLException;

    Integer obtenerIdActual() throws SQLException;

    boolean atraparUniqueRut(String rut) throws SQLException;

    boolean atraparUniqueCorreo(String correo) throws SQLException;
   
}
