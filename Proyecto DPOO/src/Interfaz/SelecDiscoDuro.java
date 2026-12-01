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

public class SelecDiscoDuro extends JDialog {

	private final JPanel contentPanel = new JPanel();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			SelecDiscoDuro dialog = new SelecDiscoDuro();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public SelecDiscoDuro() {
		setBounds(100, 100, 600, 460);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(Color.GRAY);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblEscogerDiscoDuro = new JLabel("escoger Disco Duro");
			lblEscogerDiscoDuro.setForeground(Color.WHITE);
			lblEscogerDiscoDuro.setFont(new Font("Arial Black", Font.PLAIN, 15));
			lblEscogerDiscoDuro.setBackground(Color.WHITE);
			lblEscogerDiscoDuro.setBounds(195, 70, 200, 22);
			contentPanel.add(lblEscogerDiscoDuro);
		}
		{
			JLabel label = new JLabel("Computer Design\r\n");
			label.setForeground(Color.WHITE);
			label.setFont(new Font("Algerian", Font.PLAIN, 50));
			label.setBackground(Color.WHITE);
			label.setBounds(78, 13, 430, 67);
			contentPanel.add(label);
		}
		{
			Button button = new Button("OK\r\n");
			button.setForeground(Color.WHITE);
			button.setBackground(Color.BLACK);
			button.setActionCommand("  REPORTES\r\n");
			button.setBounds(359, 374, 101, 29);
			contentPanel.add(button);
		}
		{
			Button button = new Button("VOLVER");
			button.setForeground(Color.WHITE);
			button.setBackground(Color.BLACK);
			button.setActionCommand("  REPORTES\r\n");
			button.setBounds(471, 374, 101, 29);
			contentPanel.add(button);
		}
		{
			JLabel label = new JLabel("cantidad:");
			label.setForeground(Color.WHITE);
			label.setFont(new Font("Arial Black", Font.PLAIN, 15));
			label.setBackground(Color.WHITE);
			label.setBounds(36, 374, 128, 22);
			contentPanel.add(label);
		}
		{
			JComboBox comboBox = new JComboBox();
			comboBox.setBounds(128, 374, 101, 22);
			contentPanel.add(comboBox);
		}
		{
			JList list = new JList();
			list.setBounds(36, 124, 519, 225);
			contentPanel.add(list);
		}
	}

}
