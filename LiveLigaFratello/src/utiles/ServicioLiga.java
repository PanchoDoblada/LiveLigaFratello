
package utiles;

import java.sql.SQLException;
import java.util.List;

import dao.EquipoDaoImpl;
import dao.JugadorDaoImpl;
import dao.PartidoDaoImpl;
import modelo.Equipo;
import modelo.Jugador;
import modelo.Partido;

public class ServicioLiga {

    private EquipoDaoImpl equipoDao = new EquipoDaoImpl();
    private JugadorDaoImpl jugadorDao = new JugadorDaoImpl();
    private PartidoDaoImpl partidoDao = new PartidoDaoImpl();

    public void comenzarLiga() throws SQLException {

        // Comprobamos que no exista ya un calendario

        if (!partidoDao.obtenerTodosLosPartidos().isEmpty()) {
            throw new IllegalStateException(
                    "Ya existe una liga generada. Reiníciala antes de comenzar otra."
            );
        }

        // Recuperamos todos los equipos

        List<Equipo> equipos = equipoDao.obtenerTodosLosEquipos();

        // Comprobamos el mínimo de equipos

        if (equipos.size() < 9) {
            throw new IllegalStateException(
                    "Se necesitan al menos 9 equipos para comenzar la liga."
            );
        }

        // Recuperamos todos los jugadores

        List<Jugador> jugadores = jugadorDao.obtenerTodosLosJugadores();

        // Comprobamos que cada equipo tenga al menos 7 jugadores

        for (Equipo equipo : equipos) {

            int contador = 0;

            for (Jugador jugador : jugadores) {

                if (jugador.getId_equipo() == equipo.getId_equipo()) {
                    contador++;
                }
            }

            if (contador < 7) {
                throw new IllegalStateException(
                        "El equipo " + equipo.getNombre()
                        + " necesita al menos 7 jugadores."
                );
            }
        }

        // Generamos el calendario

        List<Partido> partidos =
                GeneradorCalendario.generarCalendario(equipos);

        // Guardamos todos los partidos en MySQL

        partidoDao.agregarTodosLosPartidos(partidos);
    }
}
