package Logica;
import Logica.Componente;

import java.util.ArrayList;

public class Computadora {
	private String nombreProp;
	private float precio;
	private int cantCPU;
	private int cantRAM;
	private int cantDiscoDuro;
	private ArrayList <Componente> componentesPC;
	
	public Computadora(String nombreProp, float precio, int cantCPU, int cantRAM, int cantDiscoDuro){
		this.setNombreProp(nombreProp);
		this.setPrecio(precio);
		this.setCantCPU(cantCPU);
		this.setCantRAM(cantRAM);
		this.setCantDiscoDuro(cantDiscoDuro);
		this.componentesPC = new ArrayList <Componente>();
	}

	public String getNombreProp() {
		return nombreProp;
	}

	public void setNombreProp(String nombreProp) {
		this.nombreProp = nombreProp;
	}

	public float getPrecio() {
		return precio;
	}

	public void setPrecio(float precio) {
		this.precio = precio;
	}

	public int getCantCPU() {
		return cantCPU;
	}

	public void setCantCPU(int cantCPU) {
		this.cantCPU = cantCPU;
	}

	public int getCantRAM() {
		return cantRAM;
	}

	public void setCantRAM(int cantRAM) {
		this.cantRAM = cantRAM;
	}

	public int getCantDiscoDuro() {
		return cantDiscoDuro;
	}

	public void setCantDiscoDuro(int cantDiscoDuro) {
		this.cantDiscoDuro = cantDiscoDuro;
	}
	public ArrayList <Componente> getComponente(){
		return componentesPC;
	}
	public void agregarComponente (Componente componente){
		componentesPC.add(componente);
	}
	
}
