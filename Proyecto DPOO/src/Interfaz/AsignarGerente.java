package Interfaz;
import Logica.Tienda;

public class AsignarGerente {
		
	
	public void AsignarGerente(Tienda tienda){
	    int i;
		boolean esGerente = false;
		
		for(i = 0; i < tienda.getTrabajadores().size(); i++){
			if(tienda.getTrabajadores().get(i).getCargo() == "Gerente"){
				esGerente = true;
				System.out.println("Este trabajador ya era el Gerente");
			}else{
				System.out.println("Desea hacer que este trabajador sea el Gerente?");
				
			}
		}
	}
}
