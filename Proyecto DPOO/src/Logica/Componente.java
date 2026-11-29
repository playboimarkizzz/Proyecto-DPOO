package Logica;

public abstract class Componente {
	protected int cant;
	protected String numSerie;
	protected float precio;
	
	public Componente (int cant, String numSerie, float precio){
		this.setCant(cant);
		this.setNumSerie(numSerie);
		this.setPrecio(precio);		
	}
	
	public int getCant() {
		return cant;
	}
	public void setCant(int cant) {
		this.cant = cant;
	}
	public String getNumSerie(){
		return numSerie;
	}
	public void setNumSerie(String numSerie){
		this.numSerie = numSerie;
	}
	public float getPrecio(){
		return precio;
	}
	public void setPrecio(float precio){
		this.precio = precio;
	}
	
}
