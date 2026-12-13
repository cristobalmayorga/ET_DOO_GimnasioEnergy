package com.gimnasioenergy.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.gimnasioenergy.ConexionDB.ConexionDB;
import com.gimnasioenergy.Modelo.Membresia;
import com.gimnasioenergy.Modelo.PlanBasico;
import com.gimnasioenergy.Modelo.PlanFull;
import com.gimnasioenergy.Modelo.Socio;

public class MembresiaDAOOracle implements MembresiaDAO
{
    private final ConexionDB conexion = new ConexionDB();

    @Override
    public boolean guardar(Membresia membresia)
    {
        String sql = "INSERT INTO membresias (codigo, estado, precio_base, meses, tipo, id_socio) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = conexion.getConnection())
        {
            if (conn == null)
            {
                return false;
            }

            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql, new String[]{"ID"}))
            {
                ps.setString(1, membresia.getCodigo());
                ps.setString(2, membresia.getEstado());
                ps.setDouble(3, membresia.getPrecio_base());
                ps.setInt(4, membresia.getMeses());
                ps.setString(5, membresia.getTipo());
                ps.setInt(6, membresia.getSocio().getId());

                if (ps.executeUpdate() == 0)
                {
                    conn.rollback();
                    return false;
                }

                Integer id;

                try (ResultSet rs = ps.getGeneratedKeys())
                {
                    if (rs.next())
                    {
                        id = rs.getInt(1);
                    }
                    else
                    {
                        conn.rollback();
                        return false;
                    }
                }

                int filasAfectadas = 0;

                if (membresia instanceof PlanBasico)
                {
                    PlanBasico basico = (PlanBasico) membresia;

                    String sqlBasico = "INSERT INTO plan_basico (membresia_id, dias_por_semana, acceso_casillero) VALUES (?, ?, ?)";

                    try (PreparedStatement psBasico = conn.prepareStatement(sqlBasico))
                    {
                        psBasico.setInt(1, id);
                        psBasico.setInt(2, basico.getDias_por_semana());
                        psBasico.setInt(3, basico.getAcceso_casillero() ? 1 : 0);

                        filasAfectadas = psBasico.executeUpdate();
                    }
                }
                else if (membresia instanceof PlanFull)
                {
                    PlanFull full = (PlanFull) membresia;

                    String sqlFull = "INSERT INTO plan_full (membresia_id, clases_grupales, entrenador_personal) VALUES (?, ?, ?)";

                    try (PreparedStatement psFull = conn.prepareStatement(sqlFull))
                    {
                        psFull.setInt(1, id);
                        psFull.setInt(2, full.getClases_grupales());
                        psFull.setInt(3, full.getEntrenador_personal() ? 1 : 0);

                        filasAfectadas = psFull.executeUpdate();
                    }
                }

                if (filasAfectadas > 0)
                {
                    conn.commit();
                    membresia.setMem(id);
                    return true;
                }

                conn.rollback();
                return false;
            }
            catch (SQLException e)
            {
                conn.rollback();
                throw e;
            }
        }
        catch (SQLException sqlException)
        {
            System.out.println("ERROR dentro de MembresiaDAOOracle - guardar: " + sqlException.getMessage());
            return false;
        }
    }

    @Override
    public ArrayList<Membresia> obtenerTodos()
    {
        ArrayList<Membresia> lista = new ArrayList<>();

        String sql = "SELECT m.id, m.codigo, m.estado, m.precio_base, m.meses, m.tipo, "
                   + "s.id AS socio_id, s.rut, s.nombre, s.correo, "
                   + "b.dias_por_semana, b.acceso_casillero, "
                   + "f.clases_grupales, f.entrenador_personal "
                   + "FROM membresias m "
                   + "INNER JOIN socios s ON m.id_socio = s.id "
                   + "LEFT JOIN plan_basico b ON m.id = b.membresia_id "
                   + "LEFT JOIN plan_full f ON m.id = f.membresia_id "
                   + "ORDER BY m.id ASC";

        try (Connection conn = conexion.getConnection())
        {
            if (conn == null)
            {
                return null;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery())
            {
                while (rs.next())
                {
                    Integer id = rs.getInt("id");
                    String codigo = rs.getString("codigo");
                    String estado = rs.getString("estado");
                    Double precio_base = rs.getDouble("precio_base");
                    Integer meses = rs.getInt("meses");
                    String tipo = rs.getString("tipo");

                    Socio socio = new Socio(
                        rs.getInt("socio_id"),
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("correo")
                    );

                    if (tipo.equals("BASICO"))
                    {
                        PlanBasico basico = new PlanBasico(
                            id,
                            codigo,
                            estado,
                            precio_base,
                            meses,
                            socio,
                            rs.getInt("dias_por_semana"),
                            rs.getInt("acceso_casillero") == 1
                        );

                        lista.add(basico);
                    }
                    else if (tipo.equals("FULL"))
                    {
                        PlanFull full = new PlanFull(
                            id,
                            codigo,
                            estado,
                            precio_base,
                            meses,
                            socio,
                            rs.getInt("clases_grupales"),
                            rs.getInt("entrenador_personal") == 1
                        );

                        lista.add(full);
                    }
                }
            }
        }
        catch (SQLException e)
        {
            System.out.println("Error al listar membresias: " + e.getMessage());
            return null;
        }

        return lista;
    }

    @Override
    public boolean actualizar(Membresia membresia)
    {
        String sql = "UPDATE membresias SET estado = ?, precio_base = ?, meses = ?, id_socio = ? WHERE id = ? AND tipo = ?";

        try (Connection conn = conexion.getConnection())
        {
            if (conn == null)
            {
                return false;
            }

            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql))
            {
                ps.setString(1, membresia.getEstado());
                ps.setDouble(2, membresia.getPrecio_base());
                ps.setInt(3, membresia.getMeses());
                ps.setInt(4, membresia.getSocio().getId());
                ps.setInt(5, membresia.getMem());
                ps.setString(6, membresia.getTipo());

                if (ps.executeUpdate() == 0)
                {
                    conn.rollback();
                    return false;
                }

                int filasAfectadas = 0;

                if (membresia instanceof PlanBasico)
                {
                    PlanBasico basico = (PlanBasico) membresia;

                    String sqlBasico = "UPDATE plan_basico SET dias_por_semana = ?, acceso_casillero = ? WHERE membresia_id = ?";

                    try (PreparedStatement psBasico = conn.prepareStatement(sqlBasico))
                    {
                        psBasico.setInt(1, basico.getDias_por_semana());
                        psBasico.setInt(2, basico.getAcceso_casillero() ? 1 : 0);
                        psBasico.setInt(3, basico.getMem());

                        filasAfectadas = psBasico.executeUpdate();
                    }
                }
                else if (membresia instanceof PlanFull)
                {
                    PlanFull full = (PlanFull) membresia;

                    String sqlFull = "UPDATE plan_full SET clases_grupales = ?, entrenador_personal = ? WHERE membresia_id = ?";

                    try (PreparedStatement psFull = conn.prepareStatement(sqlFull))
                    {
                        psFull.setInt(1, full.getClases_grupales());
                        psFull.setInt(2, full.getEntrenador_personal() ? 1 : 0);
                        psFull.setInt(3, full.getMem());

                        filasAfectadas = psFull.executeUpdate();
                    }
                }

                if (filasAfectadas > 0)
                {
                    conn.commit();
                    return true;
                }

                conn.rollback();
                return false;
            }
            catch (SQLException e)
            {
                conn.rollback();
                throw e;
            }
        }
        catch (SQLException e)
        {
            System.out.println("Error al actualizar membresia: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(Integer id)
    {
        String sqlBasico = "DELETE FROM plan_basico WHERE membresia_id = ?";
        String sqlFull = "DELETE FROM plan_full WHERE membresia_id = ?";
        String sqlMembresia = "DELETE FROM membresias WHERE id = ?";

        try (Connection conn = conexion.getConnection())
        {
            if (conn == null)
            {
                return false;
            }

            conn.setAutoCommit(false);

            try (PreparedStatement psBasico = conn.prepareStatement(sqlBasico);
                 PreparedStatement psFull = conn.prepareStatement(sqlFull);
                 PreparedStatement psMembresia = conn.prepareStatement(sqlMembresia))
            {
                psBasico.setInt(1, id);
                psBasico.executeUpdate();

                psFull.setInt(1, id);
                psFull.executeUpdate();

                psMembresia.setInt(1, id);

                int filasAfectadas = psMembresia.executeUpdate();

                if (filasAfectadas > 0)
                {
                    conn.commit();
                    return true;
                }

                conn.rollback();
                return false;
            }
            catch (SQLException e)
            {
                conn.rollback();
                throw e;
            }
        }
        catch (SQLException e)
        {
            System.out.println("Error al eliminar membresia: " + e.getMessage());
            return false;
        }
    }
}