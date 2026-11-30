package modelo;

public class Jugador {
	
	private int id_jugador;
	private String nombre;
	private int dorsal;
	private Posicion posicion;
	private int id_equipo;
	
	public Jugador(String nombre, int dorsal, Posicion posicion, int id_equipo) {
		this.nombre = nombre;
		this.dorsal = dorsal;
		this.posicion = posicion;
		this.id_equipo = id_equipo;
	}

	public int getId_jugador() {
		return id_jugador;
	}
	
	public void setId_jugador(int id_jugador) {
	    this.id_jugador = id_jugador;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getDorsal() {
		return dorsal;
	}

	public void setDorsal(int dorsal) {
		this.dorsal = dorsal;
	}

	public Posicion getPosicion() {
		return posicion;
	}

	public void setPosicion(Posicion posicion) {
		this.posicion = posicion;
	}
	
	public int getId_equipo() {
		return id_equipo;
	}
	
	public void setId_equipo(int id_equipo) {
	    this.id_equipo = id_equipo;
	}

	@Override
	public String toString() {
	    return "Jugador [id: " + id_jugador + ", nombre: " + nombre + ", dorsal: " + dorsal + ", posicion: " + posicion + "]";
	}
	
}
