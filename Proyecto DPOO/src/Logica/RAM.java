package Logica;

public class RAM extends Componente{
	private String marca;
	private String tipoMemoria;
	private float cantMemoria;
	private String unidadMedida;
	
	public RAM (int cant, String numSerie, float precio, String marca, String tipoMemoria, float cantMemoria, String unidadMedida){
		super(cant, numSerie, precio);
		this.setMarca(marca);
		this.setTipoMemoria(tipoMemoria);
		this.setCantMemoria(cantMemoria);
		this.setUnidadMedida(unidadMedida);
	}
	
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getTipoMemoria() {
		return tipoMemoria;
	}
	public void setTipoMemoria(String tipoMemoria) {
		this.tipoMemoria = tipoMemoria;
	}
	public float getCantMemoria() {
		return cantMemoria;
	}
	public void setCantMemoria(float cantMemoria) {
		this.cantMemoria = cantMemoria;
	}
	public String getUnidadMedida() {
		return unidadMedida;
	}
	public void setUnidadMedida(String unidadMedida) {
		this.unidadMedida = unidadMedida;
	}
	

	
}