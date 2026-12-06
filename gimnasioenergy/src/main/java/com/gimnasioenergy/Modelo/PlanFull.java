package com.gimnasioenergy.Modelo;

public class PlanFull extends Membresia
{
    private Integer clases_grupales;

    private Boolean entrenador_personal;
    
    public PlanFull(String codigo, String estado, Double precio_base, Integer meses, Integer clases_grupales, Boolean entrenador_personal)
    {
        super(codigo, estado, precio_base, meses);
        this.clases_grupales = clases_grupales;
        this.entrenador_personal = entrenador_personal;
    }

    public PlanFull(Integer id, String codigo, String estado, Double precio_base, Integer meses, Integer clases_grupales, Boolean entrenador_personal) 
    {
        super(id, codigo, estado, precio_base, meses);
        this.clases_grupales = clases_grupales;
        this.entrenador_personal = entrenador_personal;
    }

    public Integer getClases_grupales() 
    {
        return clases_grupales;
    }

    public void setClases_grupales(Integer clases_grupales) 
    {
        this.clases_grupales = clases_grupales;
    }

    public Boolean getEntrenador_personal() 
    {
        return entrenador_personal;
    }

    public void setEntrenador_personal(Boolean entrenador_personal) 
    {
        this.entrenador_personal = entrenador_personal;
    }

    @Override 
    public String getTipo()
    {
        return "FULL";
    }

    @Override 
    public Double calcularMensualidad()
    {
        if (this.getEntrenador_personal() == true)
        {
            return this.getPrecio_base() + (1500 * this.getClases_grupales()) + 2000;
        }
        else
        {
            return this.getPrecio_base() + (1500 * this.getClases_grupales());
        }
    }
}
