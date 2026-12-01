package dao;

import java.sql.SQLException;
import java.util.List;

import modelo.Equipo;
import modelo.Partido;

public interface PartidoDao {
	
	 	Partido obtenerPartido(int id) throws SQLException;

	    void agregarPartido(Partido partido) throws SQLException;

	    void actualizarPartido(Partido partido) throws SQLException;

	    void eliminarPartido(int id) throws SQLException;

	    List<Partido> obtenerTodosLosPartidos() throws SQLException;

	    List<Partido> obtenerPartidosPorJornada(int jornada) throws SQLException;

	    void eliminarTodosLosPartidos() throws SQLException;
	    
	    void agregarTodosLosPartidos(List<Partido> partidos) throws SQLException;
	    
}
