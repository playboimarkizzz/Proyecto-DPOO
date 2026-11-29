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
	private ArrayList <Componente> componentes;
	private ArrayList <Computadora> computadoras;
	private ArrayList <Trabajador> trabajadores;
	
	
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
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public String getNombreGerente() {
		return nombreGerente;
	}
	public void setNombreGerente(String nombreGerente) {
		this.nombreGerente = nombreGerente;
	}
	public Date getFechaGerente() {
		return fechaGerente;
	}
	public void setFechaGerente(Date fechaGerente) {
		this.fechaGerente = fechaGerente;
	}
	public ArrayList <Componente> getComponentes(){
		return componentes;
	}
	public ArrayList <Computadora> getComputadores(){
		return computadoras;
	}
	public void agregarComputadora (Computadora computadora){
		computadoras.add(computadora);
	}	
	public ArrayList <Trabajador> getTrabajadores(){
		return trabajadores;
	}
	
    
	
}