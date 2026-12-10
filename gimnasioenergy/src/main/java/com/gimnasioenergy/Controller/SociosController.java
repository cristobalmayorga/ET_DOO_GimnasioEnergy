package com.gimnasioenergy.Controller;

import java.util.ArrayList;

public class SociosController 
{
    public boolean ChkSocioValido(String rut, String nombre, String correo)
    {   

        if (rut.isBlank() == true || rut.length() > 9)
        {
            return false;
        }

        if (nombre.isBlank() == true || nombre.length() > 50)
        {   
            return false;
        }

        if (correo.isBlank() == true || correo.length() > 100)
        {
            return false;
        }

        return true;
    }
}
