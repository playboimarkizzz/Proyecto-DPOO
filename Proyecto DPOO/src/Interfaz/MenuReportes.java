package Interfaz;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.Color;

import javax.swing.JLabel;

import java.awt.Font;
import java.awt.Button;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.Date;

import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JTextField;
import javax.swing.JOptionPane;

import Logica.Tienda;

public class MenuReportes extends JDialog {
	// Contiene los datos que actualiza la opcion de asignar gerente.
	private final Tienda tienda;

	/**
	 * Create the dialog.
	 */
	public MenuReportes() {
		this(new Tienda());
	}

	public MenuReportes(Tienda tienda) {
		this.tienda = tienda;
		getContentPane().setBackground(Color.GRAY);
		getContentPane().setLayout(null);
		
		JLabel label = new JLabel("Computer Design\r\n");
		label.setForeground(Color.WHITE);
		label.setFont(new Font("Algerian", Font.PLAIN, 50));
		label.setBackground(Color.WHITE);
		label.setBounds(81, 35, 489, 49);
		getContentPane().add(label);
		
		JLabel lblMenuReportes = new JLabel("menu reportes");
		lblMenuReportes.setForeground(Color.WHITE);
		lblMenuReportes.setFont(new Font("Arial Black", Font.PLAIN, 15));
		lblMenuReportes.setBackground(Color.WHITE);
		lblMenuReportes.setBounds(210, 70, 136, 49);
		getContentPane().add(lblMenuReportes);
		
		Button button = new Button("Inventario");
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
			}
		});
		button.setForeground(Color.WHITE);
		button.setBackground(Color.BLACK);
		button.setActionCommand("  REPORTES\r\n");
		button.setBounds(43, 189, 136, 38);
		getContentPane().add(button);
		
		Button button_1 = new Button("VOLVER");
		button_1.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent arg0){
				dispose();
			}
		});
		button_1.setForeground(Color.WHITE);
		button_1.setBackground(Color.BLACK);
		button_1.setActionCommand("  REPORTES\r\n");
		button_1.setBounds(494, 380, 101, 29);
		getContentPane().add(button_1);
		
		JLabel lblDiseeSuComputadora = new JLabel("dise\u00F1e su computadora a su gusto");
		lblDiseeSuComputadora.setForeground(Color.WHITE);
		lblDiseeSuComputadora.setFont(new Font("Arial Black", Font.PLAIN, 12));
		lblDiseeSuComputadora.setBackground(Color.WHITE);
		lblDiseeSuComputadora.setBounds(198, 143, 337, 39);
		getContentPane().add(lblDiseeSuComputadora);
		
		Button button_2 = new Button("Confeccionar PC");
		button_2.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent arg0){
				ReporteConfPC ventana = new ReporteConfPC();
				ventana.setVisible(true);
			}
		});
		button_2.setForeground(Color.WHITE);
		button_2.setBackground(Color.BLACK);
		button_2.setActionCommand("  REPORTES\r\n");
		button_2.setBounds(43, 142, 136, 38);
		getContentPane().add(button_2);
		
		JLabel lblObvserveNuestraLista = new JLabel("obvserve nuestra lista de componentes");
		lblObvserveNuestraLista.setForeground(Color.WHITE);
		lblObvserveNuestraLista.setFont(new Font("Arial Black", Font.PLAIN, 12));
		lblObvserveNuestraLista.setBackground(Color.WHITE);
		lblObvserveNuestraLista.setBounds(198, 188, 337, 39);
		getContentPane().add(lblObvserveNuestraLista);
		
		Button button_3 = new Button("Plantilla");
		button_3.setForeground(Color.WHITE);
		button_3.setBackground(Color.BLACK);
		button_3.setActionCommand("  REPORTES\r\n");
		button_3.setBounds(43, 237, 136, 38);
		getContentPane().add(button_3);
		
		JLabel lblConoceANuestros = new JLabel("conoce a nuestros trabajadores");
		lblConoceANuestros.setForeground(Color.WHITE);
		lblConoceANuestros.setFont(new Font("Arial Black", Font.PLAIN, 12));
		lblConoceANuestros.setBackground(Color.WHITE);
		lblConoceANuestros.setBounds(198, 236, 337, 39);
		getContentPane().add(lblConoceANuestros);
		
		Button button_4 = new Button("Asignar Gerente");
		button_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				asignarGerente();
			}
		});
		button_4.setForeground(Color.WHITE);
		button_4.setBackground(Color.BLACK);
		button_4.setActionCommand("  REPORTES\r\n");
		button_4.setBounds(43, 287, 136, 38);
		getContentPane().add(button_4);
		
		JLabel lblDecidaCualDe = new JLabel("decida qui\u00E9n ser\u00E1 el encargado");
		lblDecidaCualDe.setForeground(Color.WHITE);
		lblDecidaCualDe.setFont(new Font("Arial Black", Font.PLAIN, 12));
		lblDecidaCualDe.setBackground(Color.WHITE);
		lblDecidaCualDe.setBounds(197, 288, 384, 38);
		getContentPane().add(lblDecidaCualDe);
		setBounds(100, 100, 623, 466);
	}

	private void asignarGerente() {
		JTextField campoNombre = new JTextField(20);
		int opcion = JOptionPane.showConfirmDialog(
				this,
				campoNombre,
				"Nombre del gerente:",
				JOptionPane.OK_CANCEL_OPTION,
				JOptionPane.PLAIN_MESSAGE);
		String nombre = campoNombre.getText().trim();

		if (opcion == JOptionPane.OK_OPTION && !nombre.isEmpty()) {
			// Guarda el gerente y la fecha en que fue asignado.
			tienda.setNombreGerente(nombre);
			tienda.setFechaGerente(new Date());
			JOptionPane.showMessageDialog(
					this,
					"Gerente asignado: " + nombre,
					"Asignar gerente",
					JOptionPane.INFORMATION_MESSAGE);
		} else if (opcion == JOptionPane.OK_OPTION) {
			JOptionPane.showMessageDialog(
					this,
					"El nombre del gerente no puede estar vacio.",
					"Asignar gerente",
					JOptionPane.WARNING_MESSAGE);
		}
	}
}
