
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import modelo.Jugador;
import modelo.Posicion;
import utiles.Conexion;

public class JugadorDaoImpl implements JugadorDao {

    @Override
    public Jugador obtenerJugador(int id) throws SQLException {

        String sql = "SELECT * FROM jugadores WHERE id_jugador = ?";

        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Jugador jugador = new Jugador(
                        rs.getString("nombre"),
                        rs.getInt("dorsal"),
                        Posicion.valueOf(rs.getString("posicion")),
                        rs.getInt("id_equipo")
                    );

                    jugador.setId_jugador(rs.getInt("id_jugador"));

                    return jugador;
                }
            }
        }

        return null;
    }

    @Override
    public void agregarJugador(Jugador jugador) throws SQLException {

        String sql = "INSERT INTO jugadores (nombre, dorsal, posicion, id_equipo) VALUES (?, ?, ?, ?)";

        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, jugador.getNombre());
            ps.setInt(2, jugador.getDorsal());
            ps.setString(3, jugador.getPosicion().name());
            ps.setInt(4, jugador.getId_equipo());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {
                    jugador.setId_jugador(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public void actualizarJugador(Jugador jugador) throws SQLException {

        String sql = "UPDATE jugadores SET nombre = ?, dorsal = ?, posicion = ?, id_equipo = ? WHERE id_jugador = ?";

        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, jugador.getNombre());
            ps.setInt(2, jugador.getDorsal());
            ps.setString(3, jugador.getPosicion().name());
            ps.setInt(4, jugador.getId_equipo());
            ps.setInt(5, jugador.getId_jugador());

            ps.executeUpdate();
        }
    }

    @Override
    public void eliminarJugador(int id) throws SQLException {

        String sql = "DELETE FROM jugadores WHERE id_jugador = ?";

        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();
        }
    }

    @Override
    public List<Jugador> obtenerTodosLosJugadores() throws SQLException {

        List<Jugador> jugadores = new ArrayList<>();

        String sql = "SELECT * FROM jugadores";

        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Jugador jugador = new Jugador(
                    rs.getString("nombre"),
                    rs.getInt("dorsal"),
                    Posicion.valueOf(rs.getString("posicion")),
                    rs.getInt("id_equipo")
                );

                jugador.setId_jugador(rs.getInt("id_jugador"));

                jugadores.add(jugador);
            }
        }

        return jugadores;
    }
}
