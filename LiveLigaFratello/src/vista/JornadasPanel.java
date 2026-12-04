
package vista;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextPane;
import javax.swing.SwingConstants;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;

import dao.EquipoDaoImpl;
import dao.PartidoDaoImpl;
import modelo.Equipo;
import modelo.Partido;
import utiles.ServicioLiga;

public class JornadasPanel extends JPanel {

    private MainFrame frame;

    private JButton btnComenzarLiga;
    private JButton btnReiniciarLiga;
    private JTextPane areaJornadas;

    private ServicioLiga servicioLiga = new ServicioLiga();
    private EquipoDaoImpl equipoDao = new EquipoDaoImpl();
    private PartidoDaoImpl partidoDao = new PartidoDaoImpl();

    public JornadasPanel(MainFrame frame) {

        this.frame = frame;

        setLayout(new BorderLayout(10, 10));
        setBackground(java.awt.Color.WHITE);

        // Título

        JLabel titulo = new JLabel(
                "JORNADAS DE LA LIGA",
                SwingConstants.CENTER
        );

        add(titulo, BorderLayout.NORTH);

        // Zona donde mostraremos las jornadas

        areaJornadas = new JTextPane();

        areaJornadas.setEditable(false);

        areaJornadas.setText("Todavía no se ha generado ninguna liga.");

        JScrollPane scroll = new JScrollPane(
                areaJornadas,
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        add(scroll, BorderLayout.CENTER);

        // Panel de botones

        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 10)
        );

        panelBotones.setBackground(java.awt.Color.WHITE);

        btnComenzarLiga = new JButton("Comenzar liga");

        btnComenzarLiga.setEnabled(frame.esAdminActual());

        btnComenzarLiga.addActionListener(e -> comenzarLiga());

        panelBotones.add(btnComenzarLiga);

        btnReiniciarLiga = new JButton("Reiniciar liga");

        btnReiniciarLiga.setEnabled(frame.esAdminActual());

        btnReiniciarLiga.addActionListener(e -> reiniciarLiga());

        panelBotones.add(btnReiniciarLiga);

        add(panelBotones, BorderLayout.SOUTH);

        cargarJornadas();
    }

    private void comenzarLiga() {

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Quieres generar el calendario de la liga?",
                "Comenzar liga",
                JOptionPane.YES_NO_OPTION
        );

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            servicioLiga.comenzarLiga();

            JOptionPane.showMessageDialog(
                    this,
                    "¡La liga se ha generado correctamente!"
            );

            cargarJornadas();
            
            frame.getMenuPanel().actualizarPartidos();

        } catch (IllegalStateException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "No se puede comenzar la liga",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al generar la liga: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    private void cargarJornadas() {

        try {

            List<Equipo> equipos = equipoDao.obtenerTodosLosEquipos();

            List<Partido> partidos = partidoDao.obtenerTodosLosPartidos();

            // Relacionamos el ID de cada equipo con su nombre

            Map<Integer, String> nombresEquipos = new HashMap<>();

            for (Equipo equipo : equipos) {

                nombresEquipos.put(
                        equipo.getId_equipo(),
                        equipo.getNombre()
                );
            }

            // Construimos el contenido de las jornadas

            StringBuilder texto = new StringBuilder();

            if (partidos.isEmpty()) {

                texto.append(
                        "Todavía no se ha generado ninguna liga."
                );

            } else {

                int jornadaActual = 0;

                for (Partido partido : partidos) {

                    if (partido.getJornada() != jornadaActual) {

                        jornadaActual = partido.getJornada();

                        texto.append("\n========== JORNADA ")
                             .append(jornadaActual)
                             .append(" ==========\n");
                    }

                    String equipoLocal = nombresEquipos.get(
                            partido.getId_equipo_local()
                    );

                    String equipoVisitante = nombresEquipos.get(
                            partido.getId_equipo_visitante()
                    );

                    texto.append(equipoLocal)
                         .append(" - ")
                         .append(equipoVisitante);

                    if (partido.getGoles_equipo_local() == null) {

                        texto.append("    PENDIENTE");

                    } else {

                        texto.append("    ")
                             .append(partido.getGoles_equipo_local())
                             .append(" - ")
                             .append(partido.getGoles_equipo_visitante());
                    }

                    texto.append("\n");
                }
            }

            areaJornadas.setText(texto.toString());
            
         // Centramos el texto de todas las jornadas

            SimpleAttributeSet centrado = new SimpleAttributeSet();

            StyleConstants.setAlignment(
                    centrado,
                    StyleConstants.ALIGN_CENTER
            );

            areaJornadas.getStyledDocument().setParagraphAttributes(
                    0,
                    areaJornadas.getDocument().getLength(),
                    centrado,
                    false
            );

            // Volvemos al principio del calendario

            areaJornadas.setCaretPosition(0);

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al cargar las jornadas: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    private void reiniciarLiga() {

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Estás seguro de que quieres reiniciar la liga?\n\n"
                + "Se eliminarán todos los partidos y resultados.\n"
                + "Los equipos y jugadores se conservarán.",
                "Reiniciar liga",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            partidoDao.eliminarTodosLosPartidos();

            cargarJornadas();
            
            frame.getMenuPanel().actualizarPartidos();

            JOptionPane.showMessageDialog(
                    this,
                    "La liga se ha reiniciado correctamente."
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al reiniciar la liga: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }
}
