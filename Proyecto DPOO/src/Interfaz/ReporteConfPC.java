package Interfaz;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Button;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JList;

public class ReporteConfPC extends JDialog {

	private final JPanel contentPanel = new JPanel();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			ReporteConfPC dialog = new ReporteConfPC();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public ReporteConfPC() {
		setBounds(100, 100, 630, 469);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(Color.GRAY);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		Button button = new Button("VOLVER");
		button.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent arg0){
				dispose();
			}
		});
		button.setForeground(Color.WHITE);
		button.setBackground(Color.BLACK);
		button.setActionCommand("  REPORTES\r\n");
		button.setBounds(501, 383, 101, 29);
		contentPanel.add(button);
		
		JLabel label = new JLabel("Computer Design\r\n");
		label.setForeground(Color.WHITE);
		label.setFont(new Font("Algerian", Font.PLAIN, 50));
		label.setBackground(Color.WHITE);
		label.setBounds(68, 13, 440, 49);
		contentPanel.add(label);
		
		JLabel lblConfeccionarPc = new JLabel("confeccionar PC\r\n");
		lblConfeccionarPc.setForeground(Color.WHITE);
		lblConfeccionarPc.setFont(new Font("Arial Black", Font.PLAIN, 15));
		lblConfeccionarPc.setBackground(Color.WHITE);
		lblConfeccionarPc.setBounds(217, 50, 136, 49);
		contentPanel.add(lblConfeccionarPc);
		
		JLabel lblEscojaSuTarjeta = new JLabel("El primer paso es escojer la Tarjeta Madre que desea para su PC");
		lblEscojaSuTarjeta.setForeground(Color.WHITE);
		lblEscojaSuTarjeta.setFont(new Font("Arial Black", Font.PLAIN, 15));
		lblEscojaSuTarjeta.setBackground(Color.WHITE);
		lblEscojaSuTarjeta.setBounds(37, 111, 575, 49);
		contentPanel.add(lblEscojaSuTarjeta);
		
		Button button_1 = new Button("OK\r\n");
		button_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
			}
		});
		button_1.setForeground(Color.WHITE);
		button_1.setBackground(Color.BLACK);
		button_1.setActionCommand("  REPORTES\r\n");
		button_1.setBounds(388, 383, 101, 29);
		contentPanel.add(button_1);
		
		JList list = new JList();
		list.setBounds(46, 173, 513, 187);
		contentPanel.add(list);
	}
}
