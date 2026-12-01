
package utiles;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import modelo.Equipo;
import modelo.Partido;

public class GeneradorCalendario {

    public static List<Partido> generarCalendario(List<Equipo> equipos) {

        if (equipos == null || equipos.size() < 9) {
            throw new IllegalArgumentException(
                    "Se necesitan al menos 9 equipos para comenzar la liga."
            );
        }

        // Obtenemos los identificadores de los equipos

        List<Integer> idsEquipos = new ArrayList<>();

        for (Equipo equipo : equipos) {
            idsEquipos.add(equipo.getId_equipo());
        }

        // Mezclamos aleatoriamente los equipos

        Collections.shuffle(idsEquipos);

        // Si hay un número impar, añadimos un descanso (null)

        if (idsEquipos.size() % 2 != 0) {
            idsEquipos.add(null);
        }

        int totalEquipos = idsEquipos.size();
        int totalJornadasIda = totalEquipos - 1;

        List<Partido> partidos = new ArrayList<>();

        // Generamos las jornadas de ida

        for (int jornada = 1; jornada <= totalJornadasIda; jornada++) {

            for (int i = 0; i < totalEquipos / 2; i++) {

                Integer equipo1 = idsEquipos.get(i);
                Integer equipo2 = idsEquipos.get(totalEquipos - 1 - i);

                // Si alguno es null, ese equipo descansa

                if (equipo1 != null && equipo2 != null) {

                    int local;
                    int visitante;

                    // Alternamos local y visitante

                    if ((jornada + i) % 2 == 0) {
                        local = equipo1;
                        visitante = equipo2;
                    } else {
                        local = equipo2;
                        visitante = equipo1;
                    }

                    partidos.add(new Partido(
                            jornada,
                            local,
                            visitante
                    ));
                }
            }

            // Rotamos los equipos para preparar la siguiente jornada

            Integer ultimo = idsEquipos.remove(totalEquipos - 1);
            idsEquipos.add(1, ultimo);
        }

        // Generamos las jornadas de vuelta invirtiendo los campos

        int totalPartidosIda = partidos.size();

        for (int i = 0; i < totalPartidosIda; i++) {

            Partido partidoIda = partidos.get(i);

            partidos.add(new Partido(
                    partidoIda.getJornada() + totalJornadasIda,
                    partidoIda.getId_equipo_visitante(),
                    partidoIda.getId_equipo_local()
            ));
        }

        return partidos;
    }
}
