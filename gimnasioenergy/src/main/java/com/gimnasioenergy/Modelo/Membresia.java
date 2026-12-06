package com.gimnasioenergy.Modelo;

public abstract class Membresia 
{   

    public Membresia(String mem, String codigo, String estado, Double precio_base, Integer meses) {
        this.mem = mem;
        this.codigo = codigo;
        this.estado = estado;
        this.precio_base = precio_base;
        this.meses = meses;
    }

    public Membresia(String codigo, String estado, Double precio_base, Integer meses) 
    {
        this.codigo = codigo;
        this.estado = estado;
        this.precio_base = precio_base;
        this.meses = meses;
    }

    private String mem;

    private String codigo;

    private String estado;

    private Double precio_base;

    private Integer meses;

    public String getMem() 
    {
        return mem;
    }

    public void setMem(String mem) 
    {
        this.mem = mem;
    }
    
    public String getCodigo() 
    {
        return codigo;
    }

    public void setCodigo(String codigo) 
    {
        this.codigo = codigo;
    }

    public String getEstado() 
    {
        return estado;
    }

    public void setEstado(String estado) 
    {
        this.estado = estado;
    }

    public Double getPrecio_base() 
    {
        return precio_base;
    }

    public void setPrecio_base(Double precio_base) 
    {
        this.precio_base = precio_base;
    }

    public Integer getMeses() 
    {
        return meses;
    }

    public void setMeses(Integer meses) 
    {
        this.meses = meses;
    }

    public abstract String getTipo();
    
    public abstract Double calcularMensualidad();

}
