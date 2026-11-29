package Reportes.reportes2;

import java.util.Date;

import Logica.Tienda;

public class FuncionesTienda {

	// Asigna como gerente al trabajador registrado con el numero indicado.
	public boolean asignarGerente(Tienda tienda, String idTrabajador) {
		boolean asignado = false;
		int indice = tienda.buscarTrabajador(idTrabajador);

		if (indice >= 0) {
			asignado = tienda.asignarGerente(tienda.getTrabajadores().get(indice));
		}

		return asignado;
	}

	// Crea una tienda a partir de sus datos de identificacion.
	public Tienda plantillaTienda(String nombre, String id, String direccion,
			String telefono, String nombreGerente, Date fechaGerente) {
		Tienda tienda = new Tienda(nombre, id, direccion, telefono, nombreGerente, fechaGerente);
		return tienda;
	}
}
