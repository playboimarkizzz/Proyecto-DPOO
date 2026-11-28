package Logica;

public class DiscoDuro extends Componente{
	private String marca;
	private String modelo;
    private String tipoConexion;
    private float capacidad;
    private String unidadMedida;
    	
	public DiscoDuro(int cant, String numSerie, float precio, String marca, String modelo, String tipoConexion, float capacidad, String unidadMedida){
		super(cant, numSerie, precio);
		this.setMarca(marca);
		this.setModelo(modelo);
		this.setTipoConexion(tipoConexion);
		this.setCapacidad(capacidad);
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

	public float getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(float capacidad) {
		this.capacidad = capacidad;
	}

	public String getUnidadMedida() {
		return unidadMedida;
	}

	public void setUnidadMedida(String unidadMedida) {
		this.unidadMedida = unidadMedida;
	}
}
