package Logica;

public class CPU extends Componente{
	private String marca;
	private String modelo;
	private String tipoConexion;
	private float velocidad;
	private String unidadMedida;
	
	public CPU(int cant, String numSerie, float precio,String marca, String modelo, String tipoConexion, float velocidad, String unidadMedida){
		super(cant, numSerie, precio);
		this.setMarca(marca);
		this.setModelo(modelo);
		this.setTipoConexion(tipoConexion);
		this.setVelocidad(velocidad);
		this.setUnidadMedida(unidadMedida);
		
	}
	
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getTipoConexion() {
		return tipoConexion;
	}
	public void setTipoConexion(String tipoConexion) {
		this.tipoConexion = tipoConexion;
	}
	public float getVelocidad() {
		return velocidad;
	}
	public void setVelocidad(float velocidad) {
		this.velocidad = velocidad;
	}
	public String getUnidadMedida() {
		return unidadMedida;
	}
	public void setUnidadMedida(String unidadMedida) {
		this.unidadMedida = unidadMedida;
	}
	
	
	
}
