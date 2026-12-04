
package utiles;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import dao.EquipoDaoImpl;
import dao.PartidoDaoImpl;
import modelo.Clasificacion;
import modelo.Equipo;
import modelo.Partido;

public class ServicioClasificacion {

    private EquipoDaoImpl equipoDao = new EquipoDaoImpl();
    private PartidoDaoImpl partidoDao = new PartidoDaoImpl();

    public List<Clasificacion> obtenerClasificacion() throws SQLException {

        // Recuperamos equipos y partidos

        List<Equipo> equipos = equipoDao.obtenerTodosLosEquipos();

        List<Partido> partidos = partidoDao.obtenerTodosLosPartidos();

        // Creamos una clasificación para cada equipo

        Map<Integer, Clasificacion> clasificaciones = new HashMap<>();

        for (Equipo equipo : equipos) {

            clasificaciones.put(
                    equipo.getId_equipo(),
                    new Clasificacion(equipo)
            );
        }

        // Recorremos los partidos disputados

        for (Partido partido : partidos) {

            // Ignoramos los partidos pendientes

            if (partido.getGoles_equipo_local() == null) {
                continue;
            }

            int idLocal = partido.getId_equipo_local();
            int idVisitante = partido.getId_equipo_visitante();

            int golesLocal = partido.getGoles_equipo_local();
            int golesVisitante = partido.getGoles_equipo_visitante();

            Clasificacion local = clasificaciones.get(idLocal);
            Clasificacion visitante = clasificaciones.get(idVisitante);

            if (local == null || visitante == null) {
                continue;
            }

            // Actualizamos partidos jugados

            local.setPartidosJugados(local.getPartidosJugados() + 1);

            visitante.setPartidosJugados(
                    visitante.getPartidosJugados() + 1
            );

            // Actualizamos goles

            local.setGolesFavor(local.getGolesFavor() + golesLocal);

            local.setGolesContra(local.getGolesContra() + golesVisitante);

            visitante.setGolesFavor(
                    visitante.getGolesFavor() + golesVisitante
            );

            visitante.setGolesContra(
                    visitante.getGolesContra() + golesLocal
            );

            // Calculamos victorias, empates y derrotas

            if (golesLocal > golesVisitante) {

                local.setPartidosGanados(local.getPartidosGanados() + 1);

                visitante.setPartidosPerdidos(
                        visitante.getPartidosPerdidos() + 1
                );

                local.setPuntos(local.getPuntos() + 3);

            } else if (golesLocal < golesVisitante) {

                visitante.setPartidosGanados(
                        visitante.getPartidosGanados() + 1
                );

                local.setPartidosPerdidos(local.getPartidosPerdidos() + 1);

                visitante.setPuntos(visitante.getPuntos() + 3);

            } else {

                local.setPartidosEmpatados(
                        local.getPartidosEmpatados() + 1
                );

                visitante.setPartidosEmpatados(
                        visitante.getPartidosEmpatados() + 1
                );

                local.setPuntos(local.getPuntos() + 1);

                visitante.setPuntos(visitante.getPuntos() + 1);
            }
        }

        // Convertimos el mapa en una lista

        List<Clasificacion> resultado =
                new ArrayList<>(clasificaciones.values());

        // Ordenamos la clasificación

        resultado.sort(
                Comparator.comparingInt(Clasificacion::getPuntos)
                        .reversed()
                        .thenComparing(
                                Comparator.comparingInt(
                                        Clasificacion::getDiferenciaGoles
                                ).reversed()
                        )
                        .thenComparing(
                                Comparator.comparingInt(
                                        Clasificacion::getGolesFavor
                                ).reversed()
                        )
                        .thenComparing(
                                c -> c.getEquipo().getNombre(),
                                String.CASE_INSENSITIVE_ORDER
                        )
        );

        return resultado;
    }
}
