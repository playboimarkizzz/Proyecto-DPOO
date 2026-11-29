package Logica;
import java.util.ArrayList;
import java.util.Date;

public class Tienda {
	private String nombre;
	private String id;
	private String direccion;
	private String telefono;
	private String nombreGerente;
	private Date fechaGerente;
	private Trabajador gerente;
	private ArrayList <Componente> componentes;
	private ArrayList <Computadora> computadoras;
	private ArrayList <Trabajador> trabajadores;
	
	// Crea una tienda e inicializa sus colecciones.
	public Tienda(String nombre, String id, String direccion, String telefono, String nombreGerente, Date fechaGerente){
		this.setNombre(nombre);
		this.setId(id);
		this.setDireccion(direccion);
		this.setTelefono(telefono);
		this.setNombreGerente(nombreGerente);
		this.setFechaGerente(fechaGerente);
		this.componentes = new ArrayList <Componente>();
		this.computadoras = new ArrayList <Computadora>();
		this.trabajadores = new ArrayList <Trabajador>();
	}
	
	// Devuelve el nombre de la tienda.
	public String getNombre() {
		return nombre;
	}
	// Modifica el nombre de la tienda.
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	// Devuelve el identificador de la tienda.
	public String getId() {
		return id;
	}
	// Modifica el identificador de la tienda.
	public void setId(String id) {
		this.id = id;
	}
	// Devuelve la direccion de la tienda.
	public String getDireccion() {
		return direccion;
	}
	// Modifica la direccion de la tienda.
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	// Devuelve el telefono de la tienda.
	public String getTelefono() {
		return telefono;
	}
	// Modifica el telefono de la tienda.
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	// Devuelve el nombre del gerente.
	public String getNombreGerente() {
		return nombreGerente;
	}
	// Modifica el nombre del gerente.
	public void setNombreGerente(String nombreGerente) {
		this.nombreGerente = nombreGerente;
	}
	// Devuelve la fecha desde que ocupa el cargo el gerente.
	public Date getFechaGerente() {
		return fechaGerente;
	}
	// Modifica la fecha desde que ocupa el cargo el gerente.
	public void setFechaGerente(Date fechaGerente) {
		this.fechaGerente = fechaGerente;
	}
	// Devuelve el trabajador asignado como gerente.
	public Trabajador getGerente() {
		return gerente;
	}

	// Devuelve los componentes disponibles en el inventario.
	public ArrayList <Componente> getComponentes(){
		return componentes;
	}

	// Devuelve las computadoras registradas en la tienda.
	public ArrayList <Computadora> getComputadores(){
		return computadoras;
	}

	// Agrega una computadora a la tienda.
	public void agregarComputadora(Computadora computadora){
		computadoras.add(computadora);
	}

	// Devuelve los trabajadores registrados en la tienda.
	public ArrayList <Trabajador> getTrabajadores(){
		return trabajadores;
	}

	// Busca un componente por su numero de serie y devuelve su posicion.
	public int buscarComponente(String numSerie) {
		int indice = -1;
		int i = 0;

		while (i < componentes.size() && indice == -1) {
			if (componentes.get(i).getNumSerie().equals(numSerie)) {
				indice = i;
			}
			i++;
		}

		return indice;
	}

	// Agrega al inventario un componente nuevo con cantidad disponible.
	public boolean agregarComponente(Componente componente) {
		boolean agregado = false;
		int indice = buscarComponente(componente.getNumSerie());

		if (indice == -1 && componente.getCant() > 0) {
			componentes.add(componente);
			agregado = true;
		}

		return agregado;
	}

	// Aumenta la cantidad disponible de un componente registrado.
	public boolean registrarCantidad(String numSerie, int cantidad) {
		boolean registrado = false;
		int indice = buscarComponente(numSerie);

		if (indice >= 0 && cantidad > 0) {
			Componente componente = componentes.get(indice);

			if (componente.getCant() >= 0
					&& componente.getCant() <= Integer.MAX_VALUE - cantidad) {
				componente.setCant(componente.getCant() + cantidad);
				registrado = true;
			}
		}

		return registrado;
	}

	// Reduce la cantidad disponible de un componente registrado.
	public boolean retirarComponente(String numSerie, int cantidad) {
		boolean retirado = false;
		int indice = buscarComponente(numSerie);

		if (indice >= 0 && cantidad > 0) {
			Componente componente = componentes.get(indice);

			if (componente.getCant() >= cantidad) {
				componente.setCant(componente.getCant() - cantidad);
				retirado = true;
			}
		}

		return retirado;
	}

	// Agrega un trabajador si su numero unico no esta registrado.
	public boolean agregarTrabajador(Trabajador trabajador) {
		boolean agregado = false;
		int indice = buscarTrabajador(trabajador.getId());

		if (indice == -1) {
			trabajadores.add(trabajador);
			agregado = true;
		}

		return agregado;
	}

	// Busca un trabajador por su numero unico y devuelve su posicion.
	public int buscarTrabajador(String id) {
		int indice = -1;
		int i = 0;

		while (i < trabajadores.size() && indice == -1) {
			if (trabajadores.get(i).getId().equals(id)) {
				indice = i;
			}
			i++;
		}

		return indice;
	}

	// Asigna como gerente a un trabajador registrado que tenga ese cargo.
	public boolean asignarGerente(Trabajador trabajador) {
		boolean asignado = false;
		boolean perteneceATienda = trabajadores.contains(trabajador);

		if (perteneceATienda && "Gerente".equalsIgnoreCase(trabajador.getCargo())) {
			gerente = trabajador;
			nombreGerente = trabajador.getNombre();
			fechaGerente = new Date();
			asignado = true;
		}

		return asignado;
	}

}