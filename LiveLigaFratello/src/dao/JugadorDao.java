package dao;

import java.sql.SQLException;
import java.util.List;

import modelo.Jugador;

public interface JugadorDao {
	
	Jugador obtenerJugador(int id) throws SQLException;

    void agregarJugador(Jugador jugador) throws SQLException;

    void actualizarJugador(Jugador jugador) throws SQLException;

    void eliminarJugador(int id) throws SQLException;

    List<Jugador> obtenerTodosLosJugadores() throws SQLException;
	
}
