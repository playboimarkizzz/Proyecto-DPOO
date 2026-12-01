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
import javax.swing.JTable;

public class MostrarComputadoraCliente extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			MostrarComputadoraCliente dialog = new MostrarComputadoraCliente();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public MostrarComputadoraCliente() {
		setBounds(100, 100, 603, 461);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(Color.GRAY);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel label = new JLabel("Computer Design\r\n");
			label.setForeground(Color.WHITE);
			label.setFont(new Font("Algerian", Font.PLAIN, 50));
			label.setBackground(Color.WHITE);
			label.setBounds(76, 13, 430, 67);
			contentPanel.add(label);
		}
		{
			JLabel lblEsaEsSu = new JLabel("su idea echa realidad");
			lblEsaEsSu.setForeground(Color.WHITE);
			lblEsaEsSu.setFont(new Font("Arial Black", Font.PLAIN, 15));
			lblEsaEsSu.setBackground(Color.WHITE);
			lblEsaEsSu.setBounds(193, 73, 200, 22);
			contentPanel.add(lblEsaEsSu);
		}
		{
			Button button = new Button("OK\r\n");
			button.setForeground(Color.WHITE);
			button.setBackground(Color.BLACK);
			button.setActionCommand("  REPORTES\r\n");
			button.setBounds(362, 375, 101, 29);
			contentPanel.add(button);
		}
		{
			Button button = new Button("VOLVER");
			button.setForeground(Color.WHITE);
			button.setBackground(Color.BLACK);
			button.setActionCommand("  REPORTES\r\n");
			button.setBounds(474, 375, 101, 29);
			contentPanel.add(button);
		}
		
		table = new JTable();
		table.setBounds(49, 128, 492, 214);
		contentPanel.add(table);
	}
}
