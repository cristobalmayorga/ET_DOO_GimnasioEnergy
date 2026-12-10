package com.gimnasioenergy.Modelo;

public class PlanBasico extends Membresia
{
    private Integer dias_por_semana;
    private Boolean acceso_casillero;

    public PlanBasico(String codigo, String estado, Double precio_base, Integer meses, Socio socio, Integer dias_por_semana, Boolean acceso_casillero)
    {
        super(codigo, estado, precio_base, meses, socio);
        this.dias_por_semana = dias_por_semana;
        this.acceso_casillero = acceso_casillero;
    }

    public PlanBasico(Integer id, String codigo, String estado, Double precio_base, Integer meses, Socio socio, Integer dias_por_semana, Boolean acceso_casillero)
    {
        super(id, codigo, estado, precio_base, meses, socio);
        this.dias_por_semana = dias_por_semana;
        this.acceso_casillero = acceso_casillero;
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

    @Override
    public String getTipo()
    {
        return "BASICO";
    }

    @Override
    public Double getCalcularMensualidad()
    {
        Double total = getPrecio_base() + dias_por_semana * 1000;

        if (acceso_casillero)
        {
            total = total + 2000;
        }

        return total;
    }

    /* Se agregan Getter para evitar errores al cargar los datos de la tabla */

    public Integer getClases_grupales()
    {
        return 0;
    }

    public Boolean getEntrenador_personal()
    {
        return false;
    }

}