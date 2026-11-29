package Reportes;
import Logica.Tienda;
import Logica.Componente;
import Logica.Computadora;
import Logica.Trabajador;
import Logica.CPU;
import Logica.DiscoDuro;
import Logica.RAM;
import Logica.TarjetaMadre;
import java.util.ArrayList;

public class Reporte1{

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
		
	public boolean ConsultarDisponibilidad (Componente pedido, Tienda tienda){
	    boolean existe = false;
    	
		for(int i = 0; i < tienda.getComponentes().size(); i++){
			if(pedido.getNumSerie() == tienda.getComponentes().get(i).getNumSerie()){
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

