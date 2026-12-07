package com.gimnasioenergy.Modelo;

public abstract class Membresia implements GeneradorDetalleCobro
{
    private Integer mem;
    private String codigo;
    private String estado;
    private Double precio_base;
    private Integer meses;
    private Socio socio;

    public Membresia(String codigo, String estado, Double precio_base, Integer meses, Socio socio)
    {
        this.codigo = codigo;
        this.estado = estado;
        this.precio_base = precio_base;
        this.meses = meses;
        this.socio = socio;
    }

    public Membresia(Integer mem, String codigo, String estado, Double precio_base, Integer meses, Socio socio)
    {
        this.mem = mem;
        this.codigo = codigo;
        this.estado = estado;
        this.precio_base = precio_base;
        this.meses = meses;
        this.socio = socio;
    }

    public Integer getMem()
    {
        return mem;
    }

    public void setMem(Integer mem)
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

    public Socio getSocio()
    {
        return socio;
    }

    public void setSocio(Socio socio)
    {
        this.socio = socio;
    }

    public abstract String getTipo();

    public abstract Double calcularMensualidad();

    @Override
    public String generarDetalleCobro()
    {
        return "Codigo: " + getCodigo()
                + " | Plan: " + getTipo()
                + " | Mensualidad: $" + calcularMensualidad()
                + " | Meses: " + getMeses();
    }

    /* Getters para que cuando se le ponga a una tabla la clase Membresia, poder mostrar todos los valores de esta */

    public Integer getSocio_id()
    {   
        return socio.getId();
    }

    public String getSocio_rut()
    {
        return socio.getRut();
    }

    public String getSocio_nombre()
    {
        return socio.getNombre();
    }

    public String getSocio_correo()
    {
        return socio.getCorreo();
    }
 
}
