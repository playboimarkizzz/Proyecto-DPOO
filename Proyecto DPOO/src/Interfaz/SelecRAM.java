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
import javax.swing.JComboBox;
import javax.swing.JList;

public class SelecRAM extends JDialog {

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			SelecRAM dialog = new SelecRAM();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public SelecRAM() {
		getContentPane().setBackground(Color.GRAY);
		getContentPane().setLayout(null);
		{
			JLabel label = new JLabel("Computer Design\r\n");
			label.setForeground(Color.WHITE);
			label.setFont(new Font("Algerian", Font.PLAIN, 50));
			label.setBackground(Color.WHITE);
			label.setBounds(87, 13, 430, 67);
			getContentPane().add(label);
		}
		{
			JLabel lblEscogerRam = new JLabel("escoger RAM");
			lblEscogerRam.setForeground(Color.WHITE);
			lblEscogerRam.setFont(new Font("Arial Black", Font.PLAIN, 15));
			lblEscogerRam.setBackground(Color.WHITE);
			lblEscogerRam.setBounds(228, 73, 200, 22);
			getContentPane().add(lblEscogerRam);
		}
		{
			Button button = new Button("OK\r\n");
			button.setForeground(Color.WHITE);
			button.setBackground(Color.BLACK);
			button.setActionCommand("  REPORTES\r\n");
			button.setBounds(369, 388, 101, 29);
			getContentPane().add(button);
		}
		{
			Button button = new Button("VOLVER");
			button.setForeground(Color.WHITE);
			button.setBackground(Color.BLACK);
			button.setActionCommand("  REPORTES\r\n");
			button.setBounds(481, 388, 101, 29);
			getContentPane().add(button);
		}
		{
			JLabel label = new JLabel("cantidad:");
			label.setForeground(Color.WHITE);
			label.setFont(new Font("Arial Black", Font.PLAIN, 15));
			label.setBackground(Color.WHITE);
			label.setBounds(37, 388, 128, 22);
			getContentPane().add(label);
		}
		{
			JComboBox comboBox = new JComboBox();
			comboBox.setBounds(129, 388, 101, 22);
			getContentPane().add(comboBox);
		}
		{
			JList list = new JList();
			list.setBounds(37, 129, 526, 233);
			getContentPane().add(list);
		}
	}

}
