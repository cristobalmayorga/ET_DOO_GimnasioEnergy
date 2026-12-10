package com.gimnasioenergy.Modelo;

public class PlanFull extends Membresia
{
    private Integer clases_grupales;
    private Boolean entrenador_personal;

    public PlanFull(String codigo, String estado, Double precio_base, Integer meses, Socio socio, Integer clases_grupales, Boolean entrenador_personal)
    {
        super(codigo, estado, precio_base, meses, socio);
        this.clases_grupales = clases_grupales;
        this.entrenador_personal = entrenador_personal;
    }

    public PlanFull(Integer id, String codigo, String estado, Double precio_base, Integer meses, Socio socio, Integer clases_grupales, Boolean entrenador_personal)
    {
        super(id, codigo, estado, precio_base, meses, socio);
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
    public Double getCalcularMensualidad()
    {
        Double total = getPrecio_base() + clases_grupales * 1500;

        if (entrenador_personal)
        {
            total = total + 10000;
        }

        return total;
    }

    /* Se agregan Getter para evitar errores dentro del programa al cargar los datos */

    public Integer getDias_por_semana()
    {
        return 0;
    }

    public Boolean getAcceso_casillero()
    {
        return false;
    }

}