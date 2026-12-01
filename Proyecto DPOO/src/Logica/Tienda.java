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
	
	public Tienda() {
		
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
	
	
	public Computadora ConfeccionarPC(Computadora pedido){
        int i;
        boolean todosCompatibles = false;
  
        for( i = 1; i < pedido.getComponente().size(); i++){
            if(ValidarCompatibilidad(pedido.getComponente().get(0), pedido.getComponente().get(i)) == true){            	 
               todosCompatibles = true;
            }else{
          	   todosCompatibles = false;
          	   throw new IllegalArgumentException("No son compatibles");
            }         
        }
        if(todosCompatibles == true){
            pedido.setPrecio(CalcularPrecioTotal(pedido.getPrecio(), pedido.getCantCPU(), pedido.getCantRAM(), pedido.getCantDiscoDuro(), pedido.getComponente()));
        }
        
    return pedido;	    	
	}
	
	public boolean ConsultarDisponibilidad (Componente pedido, ArrayList <Componente> componentes){
	    boolean existe = false;
    	
		for(int i = 0; i < componentes.size(); i++){
			if(pedido.getNumSerie() == componentes.get(i).getNumSerie()){
		       existe = true;
			}else{
			   throw new IllegalArgumentException("No se encontró ningún componente como el que desea");
			}
		}
    return existe;
    }
	
	
	public boolean ValidarCompatibilidad(Componente pedido1, Componente pedido2){
		boolean esCompatible = false;
		
		if(pedido1 instanceof CPU && pedido2 instanceof TarjetaMadre){
			CPU cpu = (CPU)pedido1;
			TarjetaMadre mb = (TarjetaMadre)pedido2;
			esCompatible = cpu.getTipoConexion().equals(mb.getTipoConectorCPU());			
		}else if(pedido1 instanceof RAM && pedido2 instanceof TarjetaMadre){
			RAM ram = (RAM)pedido1;
			TarjetaMadre mb=(TarjetaMadre)pedido2;
			esCompatible = ram.getTipoMemoria().equals(mb.getTipoRamCompatible());
		}else if (pedido1 instanceof DiscoDuro && pedido2 instanceof TarjetaMadre){
			DiscoDuro dd = (DiscoDuro)pedido1;
			TarjetaMadre mb=(TarjetaMadre)pedido2;
			esCompatible = dd.getTipoConexion().equals(mb.getTipoConexDiscoDuro());
		}else{
			esCompatible = false;
		}
		
    return esCompatible;
	}
	
	public float CalcularPrecioTotal(float precio, int cantCPU, int cantRAM, int cantDiscoDuro, ArrayList <Componente> componentesPC){
		
		for(int i = 0; i < componentesPC.size(); i++){
			if(componentesPC.get(i) instanceof CPU){
				precio = componentesPC.get(i).getPrecio()*cantCPU;
			}else if(componentesPC.get(i) instanceof RAM){
				precio = componentesPC.get(i).getPrecio()*cantRAM;				
			}else if(componentesPC.get(i) instanceof DiscoDuro){
				precio = componentesPC.get(i).getPrecio()*cantDiscoDuro;
			}else if(componentesPC.get(i) instanceof TarjetaMadre){
				precio = componentesPC.get(i).getPrecio();
			}
		}
	return precio;	
	}
    
	
}