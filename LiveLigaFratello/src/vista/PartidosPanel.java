package vista;

import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import dao.EquipoDaoImpl;
import dao.PartidoDaoImpl;
import modelo.Equipo;
import modelo.Partido;
import modelo.Posicion;

public class PartidosPanel extends FondoPanel{
	
	private MainFrame frame;

	private EquipoDaoImpl equipoDao = new EquipoDaoImpl();
	private PartidoDaoImpl partidoDao = new PartidoDaoImpl();
	private JTable tablaPartidos;
	private DefaultTableModel modeloTabla;
	private JComboBox<String> comboLocal;
	private JComboBox<String> comboVisitantes;
	private JComboBox<Integer> comboJornadas;
	private JTextField golesLocalTxt;
	private JTextField golesVisitanteTxt;

	public PartidosPanel(MainFrame frame) {

	    super("/imagenes/fondo_blanco.jpg", 100);

	    this.frame = frame;

	    setLayout(new GridBagLayout());

	    // Título

	    GridBagConstraints gbcTitulo = new GridBagConstraints();

	    gbcTitulo.gridx = 0;
	    gbcTitulo.gridy = 0;
	    gbcTitulo.anchor = GridBagConstraints.NORTH;
	    gbcTitulo.insets = new Insets(20, 0, 10, 0);

	    JLabel tituloPartidos = new JLabel("Lista Partidos");

	    tituloPartidos.setFont(new Font("Arial", Font.BOLD, 22));
	    tituloPartidos.setHorizontalAlignment(JLabel.CENTER);

	    add(tituloPartidos, gbcTitulo);

	    // Formulario

	    GridBagConstraints gbcFormulario = new GridBagConstraints();

	    gbcFormulario.gridx = 0;
	    gbcFormulario.gridy = 1;
	    gbcFormulario.anchor = GridBagConstraints.NORTH;
	    gbcFormulario.insets = new Insets(0, 0, 10, 0);

	    JPanel panelFormulario = formularioJPartidos();

	    add(panelFormulario, gbcFormulario);

	    // Tabla de partidos

	    GridBagConstraints gbcTabla = new GridBagConstraints();

	    gbcTabla.gridx = 0;
	    gbcTabla.gridy = 2;
	    gbcTabla.weightx = 1;
	    gbcTabla.weighty = 1;
	    gbcTabla.fill = GridBagConstraints.BOTH;
	    gbcTabla.insets = new Insets(10, 20, 20, 20);

	    JPanel panelTabla = tablaPatidos();

	    add(panelTabla, gbcTabla);

	    // Cargamos los equipos y los partidos

	    cargarEquipos();
	    cargarPartidos();
	}
	
	private JPanel formularioJPartidos() {
		
		JPanel panel = new JPanel(new GridBagLayout());
		
	    panel.setOpaque(false);
	
	    GridBagConstraints gbcFormulario = new GridBagConstraints();
	    
	    gbcFormulario.insets = new Insets(10, 10, 10, 10);
	    
	    gbcFormulario.anchor = GridBagConstraints.WEST;
	
	    // label equipo local
	    
	    gbcFormulario.gridx = 0;
	    
	    gbcFormulario.gridy = 0;
	    
	    JLabel locallbl = new JLabel("Equipo local:");
	    
	    panel.add(locallbl, gbcFormulario);
	
	    // combo local
	    
	    gbcFormulario.gridx = 1;
	    
	    gbcFormulario.fill = GridBagConstraints.HORIZONTAL;
	    
	    comboLocal = new JComboBox<>();
	    
	    panel.add(comboLocal, gbcFormulario);
	    
	    //label visitante
	    
	    gbcFormulario.gridx = 2;
	    
	    gbcFormulario.gridy = 0;
	    
	    JLabel visitanteLbl = new JLabel("Equipo Visitante:");
	    
	    panel.add(visitanteLbl, gbcFormulario);
	    
	    // combo local
	    
	    gbcFormulario.gridx = 3;
	    
	    gbcFormulario.fill = GridBagConstraints.HORIZONTAL;
	    
	    String [] visitante = {"Selecciona equipo"};

	    comboVisitantes = new JComboBox<>();
	    
	    panel.add(comboVisitantes, gbcFormulario);
	    
	    //golesLocal lbl
	    
	    gbcFormulario.gridx = 0;
	    
	    gbcFormulario.gridy = 1;
	    
	    JLabel golesLocalLbl = new JLabel("Goles local:");
	    
	    panel.add(golesLocalLbl, gbcFormulario);
	    
	    //golesLocal txt
	    
	    gbcFormulario.gridx = 1;
	    
	    gbcFormulario.gridy = 1;
	    
	    golesLocalTxt = new JTextField(20);
	    
	    panel.add(golesLocalTxt, gbcFormulario);
	    
	    //golesVisitante lbl
	    
	    gbcFormulario.gridx = 2;
	    
	    gbcFormulario.gridy = 1;
	    
	    JLabel golesVisitanteLbl = new JLabel("Goles visitante:");
	    
	    panel.add(golesVisitanteLbl, gbcFormulario);
	    
	    //golesVisitante txt
	    
	    gbcFormulario.gridx = 3;
	    
	    gbcFormulario.gridy = 1;
	    
	    golesVisitanteTxt = new JTextField(20);
	    
	    panel.add(golesVisitanteTxt, gbcFormulario);
	    
	    //jornada lbl
	    
	    gbcFormulario.gridx = 0;
	    
	    gbcFormulario.gridy = 2;
	    
	    JLabel fechaLbl = new JLabel("Jornada:");
	    
	    panel.add(fechaLbl, gbcFormulario);
	    
	    //Selector jornada
	    
	    gbcFormulario.gridx = 1;
	    
	    gbcFormulario.gridy = 2;
	    
	    comboJornadas = new JComboBox<>();
	    
	    for(int i = 1; i <= 18; i++) {
	    	comboJornadas.addItem(i);
	    }
	    
	    panel.add(comboJornadas, gbcFormulario);
	    
	    //JButton añadir
	    
	    gbcFormulario.gridx = 0;
	    
	    gbcFormulario.gridy = 3;
	    
	    JButton addEquipo = new JButton("Añadir");
	    
	    panel.add(addEquipo, gbcFormulario);
	    
	    //JButton actualizar
	    
	    gbcFormulario.gridx = 1;
	    
	    gbcFormulario.gridy = 3;
	    
	    JButton modificarEquipoBtn = new JButton("Modificar");
	    
	    panel.add(modificarEquipoBtn, gbcFormulario);
	    
	    //JButton Listar
	    
	    gbcFormulario.gridx = 2;
	    
	    gbcFormulario.gridy = 3;
	    
	    JButton listarEquipoBtn = new JButton("Listar");
	    
	    panel.add(listarEquipoBtn, gbcFormulario);
	    
	    //JButton Eliminar
	    
	    gbcFormulario.gridx = 3;
	    
	    gbcFormulario.gridy = 3;
	    
	    JButton eliminarEquipoBtn = new JButton("Eliminar");
	    
	    panel.add(eliminarEquipoBtn, gbcFormulario);
	    
	    //JButton Limpiar
	    
	    gbcFormulario.gridx = 4;
	    
	    gbcFormulario.gridy = 3;
	    
	    gbcFormulario.weightx = 1;
	    
	    JButton limpiarEquipoBtn = new JButton("Limpiar");
	    
	    panel.add(limpiarEquipoBtn, gbcFormulario);
	    
	    addEquipo.addActionListener(e -> guardarResultado(false));

	    modificarEquipoBtn.addActionListener(e -> guardarResultado(true));
	    

	    addEquipo.setEnabled(frame.esAdminActual());

	    modificarEquipoBtn.setEnabled(frame.esAdminActual());

	    eliminarEquipoBtn.setEnabled(frame.esAdminActual());


	    listarEquipoBtn.addActionListener(e -> cargarPartidos());

	    limpiarEquipoBtn.addActionListener(e -> limpiarFormulario());
	    
	    eliminarEquipoBtn.addActionListener(e -> eliminarResultado());
	    
	    return panel;
	}
	
	private JPanel tablaPatidos() {

	    JPanel panel = new JPanel(new GridBagLayout());

	    panel.setOpaque(false);

	    String[] columnas = {
	        "ID", "Jornada", "Equipo local",
	        "Equipo visitante", "Resultado"
	    };

	    modeloTabla = new DefaultTableModel(columnas, 0) {

	        @Override
	        public boolean isCellEditable(int fila, int columna) {
	            return false;
	        }
	    };

	    tablaPartidos = new JTable(modeloTabla);

	    tablaPartidos.setSelectionMode(
	            ListSelectionModel.SINGLE_SELECTION
	    );

	    JScrollPane scroll = new JScrollPane(tablaPartidos);

	    GridBagConstraints gbc = new GridBagConstraints();

	    gbc.gridx = 0;
	    gbc.gridy = 0;
	    gbc.weightx = 1;
	    gbc.weighty = 1;
	    gbc.fill = GridBagConstraints.BOTH;

	    panel.add(scroll, gbc);

	    // Seleccionar un partido de la tabla

	    tablaPartidos.getSelectionModel().addListSelectionListener(e -> {

	        if (!e.getValueIsAdjusting()) {
	            seleccionarPartido();
	        }
	    });

	    return panel;
	}
	
	private void cargarEquipos() {

	    try {

	        List<Equipo> equipos = equipoDao.obtenerTodosLosEquipos();

	        comboLocal.removeAllItems();
	        comboVisitantes.removeAllItems();

	        for (Equipo equipo : equipos) {

	            comboLocal.addItem(equipo.getNombre());

	            comboVisitantes.addItem(equipo.getNombre());
	        }

	    } catch (SQLException e) {

	        JOptionPane.showMessageDialog(
	                this,
	                "Error al cargar los equipos: " + e.getMessage()
	        );

	        e.printStackTrace();
	    }
	}
	
	private void cargarPartidos() {


	    try {

	        List<Equipo> equipos = equipoDao.obtenerTodosLosEquipos();

	        List<Partido> partidos = partidoDao.obtenerTodosLosPartidos();

	        Map<Integer, String> nombresEquipos = new HashMap<>();

	        for (Equipo equipo : equipos) {
	            nombresEquipos.put(
	                    equipo.getId_equipo(),
	                    equipo.getNombre()
	            );
	        }

	        modeloTabla.setRowCount(0);

	        for (Partido partido : partidos) {

	            String local = nombresEquipos.get(partido.getId_equipo_local());
	            String visitante = nombresEquipos.get(partido.getId_equipo_visitante());

	            String resultado;

	            if (partido.getGoles_equipo_local() == null) {
	                resultado = "Pendiente";
	            } else {
	                resultado = partido.getGoles_equipo_local()
	                        + " - "
	                        + partido.getGoles_equipo_visitante();
	            }

	            Object[] fila = {
	                partido.getId_partido(),
	                partido.getJornada(),
	                local,
	                visitante,
	                resultado
	            };

	            modeloTabla.addRow(fila);
	        }


	    } catch (SQLException e) {

	        JOptionPane.showMessageDialog(
	                this,
	                "Error al cargar los partidos: " + e.getMessage()
	        );

	        e.printStackTrace();
	    }
	}
	
	private void seleccionarPartido() {

	    int fila = tablaPartidos.getSelectedRow();

	    if (fila == -1) {
	        return;
	    }

	    try {

	        int idPartido = (int) modeloTabla.getValueAt(fila, 0);

	        Partido partido = partidoDao.obtenerPartido(idPartido);

	        if (partido == null) {
	            return;
	        }

	        comboJornadas.setSelectedItem(partido.getJornada());

	        String nombreLocal = (String) modeloTabla.getValueAt(fila, 2);

	        String nombreVisitante = (String) modeloTabla.getValueAt(fila, 3);

	        comboLocal.setSelectedItem(nombreLocal);

	        comboVisitantes.setSelectedItem(nombreVisitante);

	        if (partido.getGoles_equipo_local() == null) {

	            golesLocalTxt.setText("");
	            golesVisitanteTxt.setText("");

	        } else {

	            golesLocalTxt.setText(
	            		String.valueOf(partido.getGoles_equipo_local())
	            );

	            golesVisitanteTxt.setText(
	                    String.valueOf(partido.getGoles_equipo_visitante())
	            );
	        }

	    } catch (SQLException e) {

	        JOptionPane.showMessageDialog(
	                this,
	                "Error al seleccionar el partido: " + e.getMessage()
	        );

	        e.printStackTrace();
	    }
	}
	
	private void limpiarFormulario() {

	    comboLocal.setSelectedIndex(0);

	    comboVisitantes.setSelectedIndex(0);

	    comboJornadas.setSelectedIndex(0);

	    golesLocalTxt.setText("");

	    golesVisitanteTxt.setText("");

	    tablaPartidos.clearSelection();
	}
	
	private void guardarResultado(boolean modificar) {

	    try {

	        // Comprobar que se han seleccionado los equipos

	        if (comboLocal.getSelectedItem() == null ||
	                comboVisitantes.getSelectedItem() == null) {

	            JOptionPane.showMessageDialog(this, "Selecciona los dos equipos.");
	            return;
	        }

	        String nombreLocal = (String) comboLocal.getSelectedItem();
	        String nombreVisitante = (String) comboVisitantes.getSelectedItem();

	        // Comprobar que no sea el mismo equipo

	        if (nombreLocal.equals(nombreVisitante)) {

	            JOptionPane.showMessageDialog(this,
	                    "El equipo local y el visitante deben ser diferentes.");
	            return;
	        }

	        // Validar los goles

	        if (golesLocalTxt.getText().trim().isEmpty() ||
	                golesVisitanteTxt.getText().trim().isEmpty()) {

	            JOptionPane.showMessageDialog(this,
	                    "Introduce los goles de ambos equipos.");
	            return;
	        }

	        int golesLocal = Integer.parseInt(golesLocalTxt.getText().trim());
	        int golesVisitante = Integer.parseInt(golesVisitanteTxt.getText().trim());

	        if (golesLocal < 0 || golesVisitante < 0) {

	            JOptionPane.showMessageDialog(this,
	                    "Los goles no pueden ser negativos.");
	            return;
	        }

	        // Recuperar los identificadores de los equipos

	        List<Equipo> equipos = equipoDao.obtenerTodosLosEquipos();

	        int idLocal = -1;
	        int idVisitante = -1;

	        for (Equipo equipo : equipos) {

	            if (equipo.getNombre().equals(nombreLocal)) {
	                idLocal = equipo.getId_equipo();
	            }

	            if (equipo.getNombre().equals(nombreVisitante)) {
	                idVisitante = equipo.getId_equipo();
	            }
	        }

	        if (idLocal == -1 || idVisitante == -1) {

	            JOptionPane.showMessageDialog(this,
	                    "No se han podido encontrar los equipos.");
	            return;
	        }

	        // Buscar el partido correspondiente en esa jornada

	        int jornada = (int) comboJornadas.getSelectedItem();

	        List<Partido> partidos =
	                partidoDao.obtenerPartidosPorJornada(jornada);

	        Partido partidoSeleccionado = null;

	        for (Partido partido : partidos) {

	            if (partido.getId_equipo_local() == idLocal &&
	                    partido.getId_equipo_visitante() == idVisitante) {

	                partidoSeleccionado = partido;
	                break;
	            }
	        }

	        if (partidoSeleccionado == null) {

	            JOptionPane.showMessageDialog(this,
	                    "No existe ese partido en la jornada seleccionada.");
	            return;
	        }

	        // Comprobar si queremos añadir o modificar

	        if (!modificar && partidoSeleccionado.getGoles_equipo_local() != null) {

	            JOptionPane.showMessageDialog(this,
	                    "Este partido ya tiene un resultado. Utiliza Modificar.");
	            return;
	        }

	        if (modificar && partidoSeleccionado.getGoles_equipo_local() == null) {

	            JOptionPane.showMessageDialog(this,
	                    "Este partido todavía no tiene resultado. Utiliza Añadir.");
	            return;
	        }

	        // Guardar el resultado

	        partidoSeleccionado.setGoles_equipo_local(golesLocal);
	        partidoSeleccionado.setGoles_equipo_visitante(golesVisitante);

	        partidoDao.actualizarPartido(partidoSeleccionado);

	        JOptionPane.showMessageDialog(this,
	                "Resultado guardado correctamente.");

	        cargarPartidos();

	        limpiarFormulario();

	    } catch (NumberFormatException e) {

	        JOptionPane.showMessageDialog(this,
	                "Los goles deben ser números enteros.");

	    } catch (SQLException e) {

	        JOptionPane.showMessageDialog(this,
	                "Error al guardar el resultado: " + e.getMessage());

	        e.printStackTrace();
	    }
	}
	
	private void eliminarResultado() {

	    int fila = tablaPartidos.getSelectedRow();

	    if (fila == -1) {

	        JOptionPane.showMessageDialog(this,
	                "Selecciona un partido de la tabla.");

	        return;
	    }

	    try {

	        int idPartido = (int) modeloTabla.getValueAt(fila, 0);

	        Partido partido = partidoDao.obtenerPartido(idPartido);

	        if (partido == null) {
	            return;
	        }

	        if (partido.getGoles_equipo_local() == null) {

	            JOptionPane.showMessageDialog(this,
	                    "Este partido ya está pendiente.");

	            return;
	        }

	        int respuesta = JOptionPane.showConfirmDialog(
	                this,
	                "¿Quieres eliminar el resultado de este partido?",
	                "Confirmar eliminación",
	                JOptionPane.YES_NO_OPTION
	        );

	        if (respuesta != JOptionPane.YES_OPTION) {
	            return;
	        }

	        // Dejamos el partido sin resultado

	        partido.setGoles_equipo_local(null);
	        partido.setGoles_equipo_visitante(null);

	        partidoDao.actualizarPartido(partido);

	        JOptionPane.showMessageDialog(this,
	                "Resultado eliminado correctamente.");

	        cargarPartidos();

	        limpiarFormulario();

	    } catch (SQLException e) {

	        JOptionPane.showMessageDialog(this,
	                "Error al eliminar el resultado: " + e.getMessage());

	        e.printStackTrace();
	    }
	}

}
