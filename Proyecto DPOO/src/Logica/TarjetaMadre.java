package Logica;
import java.util.ArrayList;

public class TarjetaMadre extends Componente {
	private String marca;
	private String modelo;
	private String tipoConectorCPU;
	private String tipoRamCompatible;
	private ArrayList <String> tipoConexDiscoDuro;
	
	public TarjetaMadre(int cant, String numSerie, float precio,String marca, String modelo, String tipoConectorCPU, String tipoRamCompatible){
		super(cant, numSerie, precio);
		this.setMarca(marca);
		this.setModelo(modelo);
		this.setTipoConectorCPU(tipoConectorCPU);
		this.setTipoRamCompatible(tipoRamCompatible);
		this.tipoConexDiscoDuro = new ArrayList <String>(); 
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

	public String getTipoConectorCPU() {
		return tipoConectorCPU;
	}

	public void setTipoConectorCPU(String tipoConectorCPU) {
		this.tipoConectorCPU = tipoConectorCPU;
	}

	public String getTipoRamCompatible() {
		return tipoRamCompatible;
	}

	public void setTipoRamCompatible(String tipoRamCompatible) {
		this.tipoRamCompatible = tipoRamCompatible;
	}
	public ArrayList <String> getTipoConexDiscoDuro(){
		return tipoConexDiscoDuro;
	}
	
}
