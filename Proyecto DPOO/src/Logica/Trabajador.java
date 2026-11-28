package Logica;

public class Trabajador {
	private String nombre;
	private String id;
	private String CI;
	private float salario;
	private String nivelEscolar;
	private String cargo;
	
	public Trabajador(String nombre, String id, String CI, float salario, String nivelEscolar, String cargo){
		this.setNombre(nombre);
		this.setId(id);
		this.setCI(CI);
		this.setSalario(salario);
		this.setNivelEscolar(nivelEscolar);
		this.setCargo(cargo);
		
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
	public String getCI() {
		return CI;
	}
	public void setCI(String cI) {
		CI = cI;
	}
	public float getSalario() {
		return salario;
	}
	public void setSalario(float salario) {
		this.salario = salario;
	}
	public String getNivelEscolar() {
		return nivelEscolar;
	}
	public void setNivelEscolar(String nivelEscolar) {
		this.nivelEscolar = nivelEscolar;
	}
	public String getCargo() {
		return cargo;
	}
	public void setCargo(String cargo) {
		this.cargo = cargo;
	}
	
	
	
}
