
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import modelo.EstadoPartido;
import modelo.Partido;
import utiles.Conexion;

public class PartidoDaoImpl implements PartidoDao {

    @Override
    public Partido obtenerPartido(int id) throws SQLException {

        String sql = "SELECT * FROM partidos WHERE id_partido = ?";

        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return crearPartidoDesdeResultSet(rs);
                }
            }
        }

        return null;
    }

    @Override
    public void agregarPartido(Partido partido) throws SQLException {

        String sql = "INSERT INTO partidos "
                + "(jornada, id_equipo_local, id_equipo_visitante, goles_local, goles_visitante) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, partido.getJornada());
            ps.setInt(2, partido.getId_equipo_local());
            ps.setInt(3, partido.getId_equipo_visitante());

            if (partido.getGoles_equipo_local() == null) {
                ps.setNull(4, java.sql.Types.INTEGER);
            } else {
                ps.setInt(4, partido.getGoles_equipo_local());
            }

            if (partido.getGoles_equipo_visitante() == null) {
                ps.setNull(5, java.sql.Types.INTEGER);
            } else {
                ps.setInt(5, partido.getGoles_equipo_visitante());
            }

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    partido.setId_partido(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public void actualizarPartido(Partido partido) throws SQLException {

        String sql = "UPDATE partidos SET jornada = ?, id_equipo_local = ?, "
                + "id_equipo_visitante = ?, goles_local = ?, goles_visitante = ? "
                + "WHERE id_partido = ?";

        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, partido.getJornada());
            ps.setInt(2, partido.getId_equipo_local());
            ps.setInt(3, partido.getId_equipo_visitante());

            if (partido.getGoles_equipo_local() == null) {
                ps.setNull(4, java.sql.Types.INTEGER);
            } else {
                ps.setInt(4, partido.getGoles_equipo_local());
            }

            if (partido.getGoles_equipo_visitante() == null) {
                ps.setNull(5, java.sql.Types.INTEGER);
            } else {
                ps.setInt(5, partido.getGoles_equipo_visitante());
            }

            ps.setInt(6, partido.getId_partido());

            ps.executeUpdate();
        }
    }

    @Override
    public void eliminarPartido(int id) throws SQLException {

        String sql = "DELETE FROM partidos WHERE id_partido = ?";

        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public List<Partido> obtenerTodosLosPartidos() throws SQLException {

        List<Partido> partidos = new ArrayList<>();

        String sql = "SELECT * FROM partidos ORDER BY jornada, id_partido";

        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                partidos.add(crearPartidoDesdeResultSet(rs));
            }
        }

        return partidos;
    }

    @Override
    public List<Partido> obtenerPartidosPorJornada(int jornada) throws SQLException {

        List<Partido> partidos = new ArrayList<>();

        String sql = "SELECT * FROM partidos WHERE jornada = ? ORDER BY id_partido";

        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, jornada);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    partidos.add(crearPartidoDesdeResultSet(rs));
                }
            }
        }

        return partidos;
    }

    @Override
    public void eliminarTodosLosPartidos() throws SQLException {

        String sql = "DELETE FROM partidos";

        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.executeUpdate();
        }
    }

    // Convierte una fila de la tabla partidos en un objeto Partido

    private Partido crearPartidoDesdeResultSet(ResultSet rs) throws SQLException {

        int jornada = rs.getInt("jornada");
        int idLocal = rs.getInt("id_equipo_local");
        int idVisitante = rs.getInt("id_equipo_visitante");

        Integer golesLocal = (Integer) rs.getObject("goles_local");
        Integer golesVisitante = (Integer) rs.getObject("goles_visitante");

        if ((golesLocal == null) != (golesVisitante == null)) {
            throw new SQLException("El partido tiene un resultado incompleto.");
        }

        Partido partido = new Partido(
                jornada,
                idLocal,
                idVisitante,
                golesLocal,
                golesVisitante
        );

        partido.setId_partido(rs.getInt("id_partido"));

        return partido;
    }
    

	@Override
	public void agregarTodosLosPartidos(List<Partido> partidos) throws SQLException {
	
	    if (partidos == null || partidos.isEmpty()) {
	        throw new IllegalArgumentException("La lista de partidos está vacía.");
	    }
	
	    String sql = "INSERT INTO partidos "
	            + "(jornada, id_equipo_local, id_equipo_visitante, goles_local, goles_visitante) "
	            + "VALUES (?, ?, ?, ?, ?)";
	
	    try (Connection con = Conexion.obtenerConexion()) {
	
	        con.setAutoCommit(false);
	
	        try (PreparedStatement ps = con.prepareStatement(sql)) {
	
	            for (Partido partido : partidos) {
	
	                ps.setInt(1, partido.getJornada());
	                ps.setInt(2, partido.getId_equipo_local());
	                ps.setInt(3, partido.getId_equipo_visitante());
	
	                if (partido.getGoles_equipo_local() == null) {
	                    ps.setNull(4, java.sql.Types.INTEGER);
	                } else {
	                    ps.setInt(4, partido.getGoles_equipo_local());
	                }
	
	                if (partido.getGoles_equipo_visitante() == null) {
	                    ps.setNull(5, java.sql.Types.INTEGER);
	                } else {
	                    ps.setInt(5, partido.getGoles_equipo_visitante());
	                }
	
	                ps.addBatch();
	            }
	
	            ps.executeBatch();
	            con.commit();
	
	        } catch (SQLException | RuntimeException e) {
	
	            con.rollback();
	            throw e;
	        }
	    }
	}

}
