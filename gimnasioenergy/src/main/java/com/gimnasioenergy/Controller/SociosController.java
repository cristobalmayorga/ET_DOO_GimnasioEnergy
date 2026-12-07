package com.gimnasioenergy.Controller;

import java.util.ArrayList;

public class SociosController 
{
    public ArrayList<String> ChkSocioValido(String rut, String nombre, String correo)
    {   
        ArrayList<String> errores = new ArrayList<>();

        if (rut.isBlank() == true || rut.length() > 9)
        {
            errores.add("El rut no puede estar vacio y el tamaño del rut no puede superar los 9 caracteres.");
        }

        if (nombre.isBlank() == true || nombre.length() > 50)
        {   
            errores.add("El nombre no puede estar vacio y el tamaño del nombre no puede superar los 50 caracteres.");
        }

        if (correo.isBlank() == true || correo.length() > 100)
        {
            System.out.println("El correo no puede estar vacio y el tamaño del correo no puede superar los 100 caracteres.");
        }

        return errores;
    }
}
