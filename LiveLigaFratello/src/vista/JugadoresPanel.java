package vista;

import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.util.List;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import dao.EquipoDaoImpl;
import dao.JugadorDaoImpl;
import modelo.Equipo;
import modelo.Posicion;

public class JugadoresPanel extends FondoPanel{

	private JComboBox<Equipo> comboEquipos;
	private JTextField nombreTxt;
	private JComboBox<Integer> comboDorsal;
	private JComboBox<Posicion> comboPosicion;
	private EquipoDaoImpl equipoDao = new EquipoDaoImpl();
	private JugadorDaoImpl jugadorDao = new JugadorDaoImpl();
	private JTable tablaJugadores;
	private DefaultTableModel modeloTabla;
	private int idJugadorSeleccionado = -1;
	
	public JugadoresPanel(MainFrame frame) {
		
		super("/imagenes/fondo_blanco.jpg", 100);	
		
		setOpaque(false);
		
		setLayout(new GridBagLayout());
		
		GridBagConstraints gbcTitulo = new GridBagConstraints();
		
		gbcTitulo.gridx = 0;
		
		gbcTitulo.gridy= 0;
		
		gbcTitulo.anchor = GridBagConstraints.NORTH;
		
		gbcTitulo.insets = new Insets(20, 0, 10, 0);
		
		JLabel tituloJugadores = new JLabel("Lista Jugadores");
		
		tituloJugadores.setFont(new Font("Arial", Font.BOLD, 22));
		
		tituloJugadores.setHorizontalAlignment(JLabel.CENTER);
		
		add(tituloJugadores, gbcTitulo);
		
		
		GridBagConstraints gbcFormulario = new GridBagConstraints();

		gbcFormulario.gridx = 0;
		gbcFormulario.gridy = 1;
		gbcFormulario.anchor = GridBagConstraints.NORTH;
		gbcFormulario.weightx = 1;
		gbcFormulario.fill = GridBagConstraints.HORIZONTAL;

		JPanel panelFormulario = formularioJugadores(frame);

		add(panelFormulario, gbcFormulario);


		// Tabla jugadores

		GridBagConstraints gbcTabla = new GridBagConstraints();

		gbcTabla.gridx = 0;
		gbcTabla.gridy = 2;
		gbcTabla.weightx = 1;
		gbcTabla.weighty = 1;
		gbcTabla.fill = GridBagConstraints.BOTH;
		gbcTabla.insets = new Insets(10, 20, 20, 20);

		JPanel panelTabla = tablaJugadores();
		
		tablaJugadores.getSelectionModel().addListSelectionListener(e -> {

		    if (!e.getValueIsAdjusting()) {

		        seleccionarJugador();
		    }
		});

		add(panelTabla, gbcTabla);

		cargarJugadores();
		
		
	}
	
	private JPanel formularioJugadores(MainFrame frame) {

		JPanel panel = new JPanel(new GridBagLayout());

	    panel.setOpaque(false);

	    GridBagConstraints gbcFormulario = new GridBagConstraints();

	    gbcFormulario.insets = new Insets(10, 10, 10, 10);

	    gbcFormulario.anchor = GridBagConstraints.WEST;

	    // label selecciona equipo

	    gbcFormulario.gridx = 0;

	    gbcFormulario.gridy = 0;

	    JLabel equipolbl = new JLabel("Selecciona equipo:");

	    panel.add(equipolbl, gbcFormulario);

	    // combo equipos

	    gbcFormulario.gridx = 1;

	    gbcFormulario.fill = GridBagConstraints.HORIZONTAL;

	    comboEquipos = new JComboBox<>();

	    cargarEquipos();

	    panel.add(comboEquipos, gbcFormulario);

	    //label nombre

	    gbcFormulario.gridx = 2;

	    gbcFormulario.gridy = 0;

	    JLabel nombrelbl = new JLabel("Nombre:");

	    panel.add(nombrelbl, gbcFormulario);

	    //txt nombre

	    gbcFormulario.gridx = 3;

	    gbcFormulario.gridy = 0;

	    nombreTxt = new JTextField(15);

	    panel.add(nombreTxt, gbcFormulario);

	    //Dorsal lbl

	    gbcFormulario.gridx = 0;

	    gbcFormulario.gridy = 1;

	    JLabel dorsalLbl = new JLabel("Dorsal:");

	    panel.add(dorsalLbl, gbcFormulario);

	    //Dorsal COMBO

	    gbcFormulario.gridx = 1;

	    gbcFormulario.gridy = 1;

	    comboDorsal = new JComboBox<>();

	    for(int i = 0; i <= 50; i++) {
	    	comboDorsal.addItem(i);
	    }

	    panel.add(comboDorsal, gbcFormulario);


	    //label posicion

	    gbcFormulario.gridx = 2;

	    gbcFormulario.gridy = 1;

	    JLabel posicionLbl = new JLabel("Posición:");

	    panel.add(posicionLbl, gbcFormulario);

	    //ENUM Posicion

	    gbcFormulario.gridx = 3;

	    gbcFormulario.gridy = 1;

	    comboPosicion = new JComboBox<>(Posicion.values());

	    panel.add(comboPosicion, gbcFormulario);

	    //JButton añadir

	    gbcFormulario.gridx = 0;

	    gbcFormulario.gridy = 2;

	    JButton addJugador = new JButton("Añadir");
	    
	    addJugador.setEnabled(frame.esAdminActual());

	    panel.add(addJugador, gbcFormulario);
	    
	    addJugador.addActionListener(e -> agregarJugador());

	    //JButton actualizar

	    gbcFormulario.gridx = 1;

	    gbcFormulario.gridy = 2;

	    JButton modificarJugadorBtn = new JButton("Modificar");
	    
	    modificarJugadorBtn.setEnabled(frame.esAdminActual());
	    
	    modificarJugadorBtn.addActionListener(e -> actualizarJugador());

	    panel.add(modificarJugadorBtn, gbcFormulario);
	    

	    //JButton Listar

	    gbcFormulario.gridx = 2;

	    gbcFormulario.gridy = 2;

	    JButton listarJugadorBtn = new JButton("Listar");
	    
	    listarJugadorBtn.addActionListener(e -> cargarJugadores());

	    panel.add(listarJugadorBtn, gbcFormulario);

	    //JButton Eliminar

	    gbcFormulario.gridx = 3;

	    gbcFormulario.gridy = 2;

	    JButton eliminarJugadorBtn = new JButton("Eliminar");
	    
	    eliminarJugadorBtn.setEnabled(frame.esAdminActual());
	    
	    eliminarJugadorBtn.addActionListener(e -> eliminarJugador());

	    panel.add(eliminarJugadorBtn, gbcFormulario);

	    //JButton Limpiar

	    gbcFormulario.gridx = 4;

	    gbcFormulario.gridy = 2;

	    gbcFormulario.weightx = 1;

	    JButton limpiarJugadorBtn = new JButton("Limpiar");
	    
	    limpiarJugadorBtn.addActionListener(e -> limpiarFormulario());

	    panel.add(limpiarJugadorBtn, gbcFormulario);

	    return panel;
	    
	}
	
	private JPanel tablaJugadores() {

	    JPanel panel = new JPanel(new GridBagLayout());

	    panel.setOpaque(false);

	    String[] columnas = {"ID", "Nombre", "Dorsal", "Posición", "Equipo"};

	    modeloTabla = new DefaultTableModel(columnas, 0) {

	        @Override
	        public boolean isCellEditable(int row, int column) {
	            return false;
	        }
	    };

	    tablaJugadores = new JTable(modeloTabla);

	    JScrollPane scroll = new JScrollPane(tablaJugadores);

	    GridBagConstraints gbc = new GridBagConstraints();

	    gbc.fill = GridBagConstraints.BOTH;
	    gbc.weightx = 1;
	    gbc.weighty = 1;

	    panel.add(scroll, gbc);

	    return panel;
	    
	}
	
	private void cargarEquipos() {

	    try {

	        List<Equipo> equipos = equipoDao.obtenerTodosLosEquipos();

	        comboEquipos.removeAllItems();

	        for (Equipo equipo : equipos) {

	            comboEquipos.addItem(equipo);
	        }

	    } catch (SQLException e) {

	        JOptionPane.showMessageDialog(
	            this,
	            "Error al cargar los equipos: " + e.getMessage(),
	            "Error",
	            JOptionPane.ERROR_MESSAGE
	        );

	        e.printStackTrace();
	    }
	    
	}
	
	private void cargarJugadores() {

	    try {

	        modeloTabla.setRowCount(0);

	        List<Equipo> equipos = equipoDao.obtenerTodosLosEquipos();

	        List<modelo.Jugador> jugadores = jugadorDao.obtenerTodosLosJugadores();

	        for (modelo.Jugador jugador : jugadores) {

	            String nombreEquipo = "";

	            for (Equipo equipo : equipos) {

	                if (equipo.getId_equipo() == jugador.getId_equipo()) {

	                    nombreEquipo = equipo.getNombre();

	                    break;
	                }
	            }

	            Object[] fila = {
	                jugador.getId_jugador(),
	                jugador.getNombre(),
	                jugador.getDorsal(),
	                jugador.getPosicion(),
	                nombreEquipo
	            };

	            modeloTabla.addRow(fila);
	        }

	    } catch (SQLException e) {

	        JOptionPane.showMessageDialog(
	            this,
	            "Error al cargar los jugadores: " + e.getMessage(),
	            "Error",
	            JOptionPane.ERROR_MESSAGE
	        );

	        e.printStackTrace();
	    }
	}
	
	private void agregarJugador() {

	    // Comprobar nombre

	    String nombre = nombreTxt.getText().trim();

	    if (nombre.isEmpty()) {

	        JOptionPane.showMessageDialog(this,
	                "Introduce el nombre del jugador.",
	                "Aviso",
	                JOptionPane.WARNING_MESSAGE);

	        return;
	    }

	    // Comprobar equipo seleccionado

	    Equipo equipoSeleccionado = (Equipo) comboEquipos.getSelectedItem();

	    if (equipoSeleccionado == null) {

	        JOptionPane.showMessageDialog(this,
	                "Selecciona un equipo.",
	                "Aviso",
	                JOptionPane.WARNING_MESSAGE);

	        return;
	    }

	    try {

	        // Obtener datos del formulario

	        int dorsal = (int) comboDorsal.getSelectedItem();

	        Posicion posicion = (Posicion) comboPosicion.getSelectedItem();

	        int idEquipo = equipoSeleccionado.getId_equipo();

	        // Crear jugador

	        modelo.Jugador jugador = new modelo.Jugador(
	                nombre,
	                dorsal,
	                posicion,
	                idEquipo
	        );

	        // Guardar en BBDD

	        jugadorDao.agregarJugador(jugador);

	        JOptionPane.showMessageDialog(this,
	                "Jugador añadido correctamente.",
	                "Éxito",
	                JOptionPane.INFORMATION_MESSAGE);

	        // Actualizar tabla

	        cargarJugadores();

	        // Limpiar nombre

	        nombreTxt.setText("");

	        comboDorsal.setSelectedIndex(0);

	        comboPosicion.setSelectedIndex(0);

	        comboEquipos.setSelectedIndex(0);

	    } catch (SQLException e) {

	    	JOptionPane.showMessageDialog(this,
	                "No se puede añadir el jugador porque ya existe otro "
	                + "jugador en este equipo con ese dorsal.",
	                "Dorsal duplicado",
	                JOptionPane.WARNING_MESSAGE);
	    }
	}
	
	private void seleccionarJugador() {

	    int fila = tablaJugadores.getSelectedRow();

	    if (fila == -1) {
	        return;
	    }

	    // Obtener datos de la fila seleccionada

	    idJugadorSeleccionado = (int) modeloTabla.getValueAt(fila, 0);

	    String nombre = (String) modeloTabla.getValueAt(fila, 1);

	    int dorsal = (int) modeloTabla.getValueAt(fila, 2);

	    String posicion = modeloTabla.getValueAt(fila, 3).toString();

	    String nombreEquipo = (String) modeloTabla.getValueAt(fila, 4);

	    // Cargar datos en el formulario

	    nombreTxt.setText(nombre);

	    comboDorsal.setSelectedItem(dorsal);

	    comboPosicion.setSelectedItem(Posicion.valueOf(posicion));

	    for (int i = 0; i < comboEquipos.getItemCount(); i++) {

	        Equipo equipo = comboEquipos.getItemAt(i);

	        if (equipo.getNombre().equals(nombreEquipo)) {

	            comboEquipos.setSelectedIndex(i);

	            break;
	        }
	    }
	}
	

	private void actualizarJugador() {
	
	    // Comprobar que hay un jugador seleccionado
	
	    if (idJugadorSeleccionado == -1) {
	
	        JOptionPane.showMessageDialog(
	                this,
	                "Selecciona un jugador de la tabla.",
	                "Aviso",
	                JOptionPane.WARNING_MESSAGE
	        );
	
	        return;
	    }
	
	    // Comprobar nombre
	
	    String nombre = nombreTxt.getText().trim();
	
	    if (nombre.isEmpty()) {
	
	        JOptionPane.showMessageDialog(
	                this,
	                "Introduce el nombre del jugador.",
	                "Aviso",
	                JOptionPane.WARNING_MESSAGE
	        );
	
	        return;
	    }
	
	    // Obtener equipo seleccionado
	
	    Equipo equipoSeleccionado =
	            (Equipo) comboEquipos.getSelectedItem();
	
	    if (equipoSeleccionado == null) {
	
	        JOptionPane.showMessageDialog(
	                this,
	                "Selecciona un equipo.",
	                "Aviso",
	                JOptionPane.WARNING_MESSAGE
	        );
	
	        return;
	    }
	
	    try {
	
	        int dorsal = (int) comboDorsal.getSelectedItem();
	
	        Posicion posicion =
	                (Posicion) comboPosicion.getSelectedItem();
	
	        int idEquipo = equipoSeleccionado.getId_equipo();
	
	        // Crear jugador con los datos modificados
	
	        modelo.Jugador jugador = new modelo.Jugador(
	                nombre,
	                dorsal,
	                posicion,
	                idEquipo
	        );
	
	        jugador.setId_jugador(idJugadorSeleccionado);
	
	        // Actualizar en BBDD
	
	        jugadorDao.actualizarJugador(jugador);
	
	        JOptionPane.showMessageDialog(
	                this,
	                "Jugador actualizado correctamente.",
	                "Éxito",
	                JOptionPane.INFORMATION_MESSAGE
	        );
	
	        // Actualizar tabla
	
	        cargarJugadores();
	
	        // Limpiar formulario
	
	        idJugadorSeleccionado = -1;
	
	        tablaJugadores.clearSelection();
	
	        nombreTxt.setText("");
	
	        comboDorsal.setSelectedIndex(0);
	
	        comboPosicion.setSelectedIndex(0);
	
	        comboEquipos.setSelectedIndex(0);
	
	    } catch (SQLException e) {
	
	        JOptionPane.showMessageDialog(
	                this,
	                "Error al actualizar el jugador: " + e.getMessage(),
	                "Error",
	                JOptionPane.ERROR_MESSAGE
	        );
	
	        e.printStackTrace();
	    }
	}
	
	private void eliminarJugador() {

	    int filaSeleccionada = tablaJugadores.getSelectedRow();

	    if (filaSeleccionada == -1) {
	        JOptionPane.showMessageDialog(this, "Selecciona un jugador de la tabla.");
	        return;
	    }

	    int confirmacion = JOptionPane.showConfirmDialog(
	            this,
	            "¿Estás seguro de que quieres eliminar este jugador?",
	            "Confirmar eliminación",
	            JOptionPane.YES_NO_OPTION
	    );

	    if (confirmacion == JOptionPane.YES_OPTION) {

	        try {

	            int idJugador = (int) modeloTabla.getValueAt(filaSeleccionada, 0);

	            jugadorDao.eliminarJugador(idJugador);

	            JOptionPane.showMessageDialog(this, "Jugador eliminado correctamente.");

	            cargarJugadores();

	            limpiarFormulario();

	        } catch (SQLException e) {

	            JOptionPane.showMessageDialog(
	                    this,
	                    "Error al eliminar el jugador: " + e.getMessage()
	            );

	            e.printStackTrace();
	        }
	    }
	}
	
	private void limpiarFormulario() {

		comboPosicion.setSelectedIndex(0);

		comboDorsal.setSelectedIndex(0);

	    nombreTxt.setText("");

	    comboEquipos.setSelectedIndex(0);

	    tablaJugadores.clearSelection();
	}
	
}
