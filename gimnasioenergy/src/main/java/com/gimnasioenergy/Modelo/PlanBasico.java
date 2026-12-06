package com.gimnasioenergy.Modelo;

public class PlanBasico extends Membresia
{
    private Integer dias_por_semana;

    private Boolean acceso_casillero;
    
    public PlanBasico(String codigo, String estado, Double precio_base, Integer meses, Integer dias_por_semana, Boolean acceso_casillero) 
    {
        super(codigo, estado, precio_base, meses);
        this.dias_por_semana = dias_por_semana;
        this.acceso_casillero = acceso_casillero;
    }

    public PlanBasico(Integer id, String codigo, String estado, Double precio_base, Integer meses, Integer dias_por_semana, Boolean acceso_casillero) 
    {
        super(id, codigo, estado, precio_base, meses);
        this.dias_por_semana = dias_por_semana;
        this.acceso_casillero = acceso_casillero;
    }

    @Override
    public Double calcularMensualidad()
    {
        if (getAcceso_casillero() == true)
        {
            return this.getPrecio_base() + (1000 * this.getDias_por_semana()) + 2000;
        }
        else
        {
            return this.getPrecio_base() + (1000 * this.getDias_por_semana());
        }
    }

    @Override 
    public String getTipo()
    {
        return "BASICO";
    }

    public Integer getDias_por_semana() 
    {
        return dias_por_semana;
    }

    public void setDias_por_semana(Integer dias_por_semana) 
    {
        this.dias_por_semana = dias_por_semana;
    }

    public Boolean getAcceso_casillero() 
    {
        return acceso_casillero;
    }

    public void setAcceso_casillero(Boolean acceso_casillero) 
    {
        this.acceso_casillero = acceso_casillero;
    }
}
