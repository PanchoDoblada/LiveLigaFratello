
package vista;

import java.awt.BorderLayout;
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
import javax.swing.SwingConstants;

import dao.EquipoDaoImpl;
import dao.PartidoDaoImpl;
import modelo.Equipo;
import modelo.Partido;
import utiles.ServicioLiga;

public class JornadasPanel extends JPanel {

    private MainFrame frame;

    private JButton btnComenzarLiga;
    private JTextArea areaJornadas;
    private ServicioLiga servicioLiga = new ServicioLiga();
    private EquipoDaoImpl equipoDao = new EquipoDaoImpl();
    private PartidoDaoImpl partidoDao = new PartidoDaoImpl();

    public JornadasPanel(MainFrame frame) {

        this.frame = frame;

        setLayout(new BorderLayout(10, 10));
        setBackground(java.awt.Color.WHITE);

        // Título

        JLabel titulo = new JLabel("JORNADAS DE LA LIGA",
                SwingConstants.CENTER);

        add(titulo, BorderLayout.NORTH);

        // Zona donde mostraremos las jornadas

        areaJornadas = new JTextArea();

        areaJornadas.setEditable(false);

        areaJornadas.setText("Todavía no se ha generado ninguna liga.");

        JScrollPane scroll = new JScrollPane(areaJornadas);

        add(scroll, BorderLayout.CENTER);

        // Panel de botones

        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 10));

        panelBotones.setBackground(java.awt.Color.WHITE);

        btnComenzarLiga = new JButton("Comenzar liga");

        btnComenzarLiga.setEnabled(frame.esAdminActual());

        btnComenzarLiga.addActionListener(e -> comenzarLiga());

        panelBotones.add(btnComenzarLiga);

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
	
	            texto.append("Todavía no se ha generado ninguna liga.");
	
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

}
