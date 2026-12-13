package com.gimnasioenergy.Controller;

import com.gimnasioenergy.Modelo.Membresia;
import com.gimnasioenergy.Modelo.PlanBasico;
import com.gimnasioenergy.Modelo.PlanFull;
import com.gimnasioenergy.Repository.MembresiaGestion;

import java.util.ArrayList;

public class MembresiaController
{
    private MembresiaGestion gestion = new MembresiaGestion();

    public ArrayList<String> validarMembresia(Membresia membresia)
    {
        ArrayList<String> errores = new ArrayList<>();

        if (membresia.getCodigo() == null || !membresia.getCodigo().matches("MEM-[0-9]{3}"))
        {
            errores.add("El codigo debe tener el formato MEM-001.");
        }

        if (membresia.getPrecio_base() == null || membresia.getPrecio_base() < 10000 || membresia.getPrecio_base() > 50000)
        {
            errores.add("El precio base debe estar entre $10.000 y $50.000.");
        }

        if (membresia.getMeses() == null || membresia.getMeses() < 1 || membresia.getMeses() > 12)
        {
            errores.add("La cantidad de meses debe estar entre 1 y 12.");
        }

        if (membresia.getSocio() == null)
        {
            errores.add("Debe seleccionar un socio.");
        }

        String estado = membresia.getEstado();

        if (!"Pendiente".equals(estado) && !"Activa".equals(estado) && !"Finalizada".equals(estado))
        {
            errores.add("El estado ingresado no es valido.");
        }

        if (membresia instanceof PlanBasico)
        {
            PlanBasico basico = (PlanBasico) membresia;

            if (basico.getDias_por_semana() == null || basico.getDias_por_semana() < 1 || basico.getDias_por_semana() > 5)
            {
                errores.add("Los dias por semana deben estar entre 1 y 5.");
            }

            if (basico.getAcceso_casillero() == null)
            {
                errores.add("Debe indicar si incluye casillero.");
            }
        }

        if (membresia instanceof PlanFull)
        {
            PlanFull full = (PlanFull) membresia;

            if (full.getClases_grupales() == null || full.getClases_grupales() < 1 || full.getClases_grupales() > 20)
            {
                errores.add("Las clases grupales deben estar entre 1 y 20.");
            }

            if (full.getEntrenador_personal() == null)
            {
                errores.add("Debe indicar si incluye entrenador personal.");
            }
        }

        return errores;
    }

    public boolean existeDuplicado(Membresia membresia)
    {
        ArrayList<Membresia> lista = gestion.obtenerTodos();

        if (lista == null)
        {
            throw new IllegalStateException("No se pudieron consultar las membresias.");
        }

        for (Membresia m : lista)
        {
            if (membresia.getMem() != null && membresia.getMem().equals(m.getMem()))
            {
                continue;
            }

            if (m.getSocio().getId().equals(membresia.getSocio().getId())
                && m.getTipo().equals(membresia.getTipo())
                && m.getEstado().equals("Pendiente"))
            {
                return true;
            }
        }

        return false;
    }

    public boolean validarCambioEstado(String anterior, String nuevo)
    {
        if (anterior.equals(nuevo))
        {
            return true;
        }

        if (anterior.equals("Pendiente") && nuevo.equals("Activa"))
        {
            return true;
        }

        if (anterior.equals("Activa") && nuevo.equals("Finalizada"))
        {
            return true;
        }

        return false;
    }

    public ArrayList<String> guardar(Membresia membresia)
    {
        ArrayList<String> errores = validarMembresia(membresia);

        if (!errores.isEmpty())
        {
            return errores;
        }

        if (!membresia.getEstado().equals("Pendiente"))
        {
            errores.add("Una membresia nueva debe comenzar como Pendiente.");
            return errores;
        }

        try
        {
            if (existeDuplicado(membresia))
            {
                errores.add("El socio ya tiene una membresia pendiente del mismo tipo.");
                return errores;
            }
        }
        catch (IllegalStateException e)
        {
            errores.add(e.getMessage());
            return errores;
        }

        if (!gestion.guardar(membresia))
        {
            errores.add("No se pudo guardar la membresia.");
        }

        return errores;
    }

    public ArrayList<Membresia> obtenerTodos()
    {
        return gestion.obtenerTodos();
    }

    public ArrayList<String> actualizar(Membresia membresia)
    {
        ArrayList<String> errores = validarMembresia(membresia);

        if (!errores.isEmpty())
        {
            return errores;
        }

        if (membresia.getMem() == null)
        {
            errores.add("Debe seleccionar una membresia.");
            return errores;
        }

        ArrayList<Membresia> lista = gestion.obtenerTodos();

        if (lista == null)
        {
            errores.add("No se pudieron consultar las membresias.");
            return errores;
        }

        Membresia anterior = null;

        for (Membresia m : lista)
        {
            if (membresia.getMem().equals(m.getMem()))
            {
                anterior = m;
                break;
            }
        }

        if (anterior == null)
        {
            errores.add("La membresia no existe.");
            return errores;
        }

        if (!anterior.getCodigo().equals(membresia.getCodigo()))
        {
            errores.add("El codigo de la membresia no se puede modificar.");
        }

        if (!anterior.getTipo().equals(membresia.getTipo()))
        {
            errores.add("El tipo de membresia no se puede modificar.");
        }

        if (!validarCambioEstado(anterior.getEstado(), membresia.getEstado()))
        {
            errores.add("No se puede realizar ese cambio de estado.");
        }

        try
        {
            if (membresia.getEstado().equals("Pendiente") && existeDuplicado(membresia))
            {
                errores.add("El socio ya tiene una membresia pendiente del mismo tipo.");
            }
        }
        catch (IllegalStateException e)
        {
            errores.add(e.getMessage());
        }

        if (!errores.isEmpty())
        {
            return errores;
        }

        if (!gestion.actualizar(membresia))
        {
            errores.add("No se pudo actualizar la membresia.");
        }

        return errores;
    }

    public boolean eliminar(Integer id)
    {
        if (id == null)
        {
            return false;
        }

        return gestion.eliminar(id);
    }

    public Integer obtenerTotalMembresias()
    {
        ArrayList<Membresia> lista = gestion.obtenerTodos();

        if (lista == null)
        {
            throw new IllegalStateException("No se pudieron consultar las membresias.");
        }

        return lista.size();
    }

    public Double obtenerTotalMensualidades()
    {
        ArrayList<Membresia> lista = gestion.obtenerTodos();

        if (lista == null)
        {
            throw new IllegalStateException("No se pudieron consultar las membresias.");
        }

        Double total = 0.0;

        for (Membresia m : lista)
        {
            total = total + m.getCalcularMensualidad();
        }

        return total;
    }
}