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
import javax.swing.JList;
import javax.swing.JComboBox;

public class SelecCPU extends JDialog {

	private final JPanel contentPanel = new JPanel();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			SelecCPU dialog = new SelecCPU();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public SelecCPU() {
		setBounds(100, 100, 596, 464);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(Color.GRAY);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		JLabel label = new JLabel("Computer Design\r\n");
		label.setForeground(Color.WHITE);
		label.setFont(new Font("Algerian", Font.PLAIN, 50));
		label.setBackground(Color.WHITE);
		label.setBounds(81, 23, 430, 67);
		contentPanel.add(label);
		
		JLabel lblEscogerCpu = new JLabel("escoger CPU");
		lblEscogerCpu.setForeground(Color.WHITE);
		lblEscogerCpu.setFont(new Font("Arial Black", Font.PLAIN, 15));
		lblEscogerCpu.setBackground(Color.WHITE);
		lblEscogerCpu.setBounds(222, 83, 200, 22);
		contentPanel.add(lblEscogerCpu);
		
		Button button = new Button("OK\r\n");
		button.setForeground(Color.WHITE);
		button.setBackground(Color.BLACK);
		button.setActionCommand("  REPORTES\r\n");
		button.setBounds(355, 378, 101, 29);
		contentPanel.add(button);
		
		Button button_1 = new Button("VOLVER");
		button_1.setForeground(Color.WHITE);
		button_1.setBackground(Color.BLACK);
		button_1.setActionCommand("  REPORTES\r\n");
		button_1.setBounds(467, 378, 101, 29);
		contentPanel.add(button_1);
		
		JList list = new JList();
		list.setBounds(32, 120, 514, 233);
		contentPanel.add(list);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setBounds(124, 378, 101, 22);
		contentPanel.add(comboBox);
		
		JLabel lblCantidad = new JLabel("cantidad:");
		lblCantidad.setForeground(Color.WHITE);
		lblCantidad.setFont(new Font("Arial Black", Font.PLAIN, 15));
		lblCantidad.setBackground(Color.WHITE);
		lblCantidad.setBounds(32, 378, 128, 22);
		contentPanel.add(lblCantidad);
	}
}
