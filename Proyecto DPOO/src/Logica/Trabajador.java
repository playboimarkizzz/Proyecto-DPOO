package Logica;

public class Trabajador {
	private String nombre;
	private final String id;
	private String CI;
	private float salario;
	private String nivelEscolar;
	private String cargo;
	
	// Crea un trabajador y establece sus  datos personales y laborales.
	public Trabajador(String nombre, String id, String CI, float salario, String nivelEscolar, String cargo){
		this.setNombre(nombre);
		this.id = id;
		this.setCI(CI);
		this.setSalario(salario);
		this.setNivelEscolar(nivelEscolar);
		this.setCargo(cargo);
		
	}
	
	// Devuelve el nombre del trabajador.
	public String getNombre() {
		return nombre;
	}
	// Modifica el nombre del trabajador.
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	// Devuelve el numero de identidad unico del trabajador.
	public String getId() {
		return id;
	}
	// Devuelve el carnet de identidad del trabajador.
	public String getCI() {
		return CI;
	}
	// Modifica el carnet de identidad del trabajador.
	public void setCI(String cI) {
		CI = cI;
	}
	// Devuelve el salario basico del trabajador.
	public float getSalario() {
		return salario;
	}
	// Modifica el salario basico del trabajador.
	public void setSalario(float salario) {
		this.salario = salario;
	}
	// Devuelve el nivel escolar del trabajador.
	public String getNivelEscolar() {
		return nivelEscolar;
	}
	// Modifica el nivel escolar del trabajador.
	public void setNivelEscolar(String nivelEscolar) {
		this.nivelEscolar = nivelEscolar;
	}
	// Devuelve el cargo del trabajador.
	public String getCargo() {
		return cargo;
	}
	// Modifica el cargo del trabajador.
	public void setCargo(String cargo) {
		this.cargo = cargo;
	}
	
	
	
}
