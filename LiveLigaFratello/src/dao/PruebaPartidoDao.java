
package dao;

import java.sql.SQLException;
import java.util.List;

import modelo.Partido;

public class PruebaPartidoDao {

    public static void main(String[] args) {

        PartidoDaoImpl partidoDao = new PartidoDaoImpl();

        try {

            List<Partido> partidos = partidoDao.obtenerTodosLosPartidos();

            System.out.println("Partidos encontrados: " + partidos.size());

            for (Partido partido : partidos) {
                System.out.println(partido);
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar los partidos:");
            e.printStackTrace();
        }
    }
}
