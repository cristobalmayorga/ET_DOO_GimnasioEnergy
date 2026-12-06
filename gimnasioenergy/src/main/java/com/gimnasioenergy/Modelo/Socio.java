package com.gimnasioenergy.Modelo;

public class Socio
{
    private Integer id;
    private String rut;
    private String nombre;
    private String correo;

    public Socio(Integer id, String rut, String nombre, String correo)
    {
        this.id = id;
        this.rut = rut;
        this.nombre = nombre;
        this.correo = correo;
    }

    public Socio(String rut, String nombre, String correo)
    {
        this.rut = rut;
        this.nombre = nombre;
        this.correo = correo;
    }

    public Integer getId()
    {
        return id;
    }

    public void setId(Integer id)
    {
        this.id = id;
    }

    public String getRut()
    {
        return rut;
    }

    public void setRut(String rut)
    {
        this.rut = rut;
    }

    public String getNombre()
    {
        return nombre;
    }

    public void setNombre(String nombre)
    {
        this.nombre = nombre;
    }

    public String getCorreo()
    {
        return correo;
    }

    public void setCorreo(String correo)
    {
        this.correo = correo;
    }
}