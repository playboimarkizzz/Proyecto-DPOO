package Interfaz;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Color;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.Font;
import java.awt.Button;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import Logica.Tienda;

public class MenuPrincipal extends JFrame {

	private JPanel contentPane;
	// Se comparte con la ventana de reportes para conservar los datos de la tienda.
	private final Tienda tienda;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MenuPrincipal frame = new MenuPrincipal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MenuPrincipal() {
		this(new Tienda());
	}

	public MenuPrincipal(Tienda tienda) {
		this.tienda = tienda;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 601, 443);
		contentPane = new JPanel();
		contentPane.setBackground(Color.GRAY);
		contentPane.setForeground(Color.BLACK);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Computer Design\r\n");
		lblNewLabel.setForeground(Color.WHITE);
		lblNewLabel.setFont(new Font("Algerian", Font.PLAIN, 50));
		lblNewLabel.setBackground(Color.WHITE);
		lblNewLabel.setBounds(62, 43, 440, 49);
		contentPane.add(lblNewLabel);
		
		Button button = new Button("     REPORTES\r\n");
		button.setActionCommand("  REPORTES\r\n");
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				// Se pasa la misma tienda para que los cambios del gerente queden guardados.
				MenuReportes ventana = new MenuReportes(tienda);
				ventana.setVisible(true);
			}
		});
		button.setForeground(Color.WHITE);
		button.setBackground(Color.BLACK);
		button.setBounds(45, 157, 136, 38);
		contentPane.add(button);
		
		Button button_1 = new Button("AGREGAR");
		button_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
			}
		});
		button_1.setActionCommand("AGREGAR");
		button_1.setForeground(Color.WHITE);
		button_1.setBackground(Color.BLACK);
		button_1.setBounds(45, 213, 136, 38);
		contentPane.add(button_1);
		
		JLabel lblYourConfidenceOnline = new JLabel("your confidence online store");
		lblYourConfidenceOnline.setForeground(Color.WHITE);
		lblYourConfidenceOnline.setFont(new Font("Arial Black", Font.PLAIN, 15));
		lblYourConfidenceOnline.setBackground(Color.WHITE);
		lblYourConfidenceOnline.setBounds(146, 84, 237, 49);
		contentPane.add(lblYourConfidenceOnline);
		
		JLabel lblEntraSiDeseas = new JLabel("entra si deseas conocer nuestros servicios");
		lblEntraSiDeseas.setForeground(Color.WHITE);
		lblEntraSiDeseas.setFont(new Font("Arial Black", Font.PLAIN, 12));
		lblEntraSiDeseas.setBackground(Color.WHITE);
		lblEntraSiDeseas.setBounds(187, 146, 354, 49);
		contentPane.add(lblEntraSiDeseas);
		
		JLabel lblEntraSiDeseas_1 = new JLabel("entra si deseas a\u00F1adir algo\r\n");
		lblEntraSiDeseas_1.setForeground(Color.WHITE);
		lblEntraSiDeseas_1.setFont(new Font("Arial Black", Font.PLAIN, 12));
		lblEntraSiDeseas_1.setBackground(Color.WHITE);
		lblEntraSiDeseas_1.setBounds(187, 202, 354, 49);
		contentPane.add(lblEntraSiDeseas_1);
		
		Button button_2 = new Button("INF. CONTACTO");
		button_2.setForeground(Color.WHITE);
		button_2.setBackground(Color.BLACK);
		button_2.setActionCommand("AGREGAR");
		button_2.setBounds(45, 268, 136, 38);
		contentPane.add(button_2);
		
		JLabel lblConoceALos = new JLabel("conoce a los desarrolladores");
		lblConoceALos.setForeground(Color.WHITE);
		lblConoceALos.setFont(new Font("Arial Black", Font.PLAIN, 12));
		lblConoceALos.setBackground(Color.WHITE);
		lblConoceALos.setBounds(187, 264, 354, 49);
		contentPane.add(lblConoceALos);
	}
}
