
package vista;

import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import modelo.Clasificacion;
import utiles.ServicioClasificacion;

public class ClasificacionPanel extends FondoPanel {

    private ServicioClasificacion servicioClasificacion = new ServicioClasificacion();

    private JTable tablaClasificacion;

    private DefaultTableModel modeloTabla;

    public ClasificacionPanel(MainFrame frame) {
        super("/imagenes/fondo_blanco.jpg", 100);

        setOpaque(false);

        setLayout(new GridBagLayout());

        // TÍTULO

        GridBagConstraints gbcTitulo = new GridBagConstraints();

        gbcTitulo.gridx = 0;
        gbcTitulo.gridy = 0;
        gbcTitulo.anchor = GridBagConstraints.NORTH;
        gbcTitulo.insets = new Insets(20, 0, 10, 0);

        JLabel tituloClasificacion = new JLabel("Clasificación");

        tituloClasificacion.setFont(new Font("Arial", Font.BOLD, 22));
        tituloClasificacion.setHorizontalAlignment(JLabel.CENTER);

        add(tituloClasificacion, gbcTitulo);

        // TABLA

        String[] columnas = {
            "Pos.", "Equipo", "PJ", "PG", "PE",
            "PP", "GF", "GC", "DG", "Pts"
        };

        modeloTabla = new DefaultTableModel(columnas, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaClasificacion = new JTable(modeloTabla);

        JScrollPane scroll = new JScrollPane(tablaClasificacion);

        GridBagConstraints gbcTabla = new GridBagConstraints();

        gbcTabla.gridx = 0;
        gbcTabla.gridy = 1;
        gbcTabla.fill = GridBagConstraints.BOTH;
        gbcTabla.weightx = 1;
        gbcTabla.weighty = 1;
        gbcTabla.insets = new Insets(10, 20, 10, 20);

        add(scroll, gbcTabla);

        // BOTÓN ACTUALIZAR

        JButton actualizarBtn = new JButton("Actualizar clasificación");

        actualizarBtn.addActionListener(e -> cargarClasificacion());

        GridBagConstraints gbcBoton = new GridBagConstraints();

        gbcBoton.gridx = 0;
        gbcBoton.gridy = 2;
        gbcBoton.anchor = GridBagConstraints.CENTER;
        gbcBoton.insets = new Insets(10, 0, 20, 0);

        add(actualizarBtn, gbcBoton);

        cargarClasificacion();
    }

    private void cargarClasificacion() {

        try {

            List<Clasificacion> clasificaciones =
                    servicioClasificacion.obtenerClasificacion();

            modeloTabla.setRowCount(0);

            int posicion = 1;

            for (Clasificacion clasificacion : clasificaciones) {

                Object[] fila = {
                    posicion++,
                    clasificacion.getEquipo().getNombre(),
                    clasificacion.getPartidosJugados(),
                    clasificacion.getPartidosGanados(),
                    clasificacion.getPartidosEmpatados(),
                    clasificacion.getPartidosPerdidos(),
                    clasificacion.getGolesFavor(),
                    clasificacion.getGolesContra(),
                    clasificacion.getDiferenciaGoles(),
                    clasificacion.getPuntos()
                };

                modeloTabla.addRow(fila);
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al cargar la clasificación: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}
