package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextPane;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.DefaultComboBoxModel;

public class Ejercicio01 implements ActionListener {

	private JFrame frmMochila;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JComboBox comboBox;
	private JTextField textField;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JScrollPane scrollPane;
	private JTextArea txtrDecimal;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio01 window = new Ejercicio01();
					window.frmMochila.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio01() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmMochila = new JFrame();
		frmMochila.setTitle("Mochila Jazmin");
		frmMochila.setBounds(100, 100, 432, 290);
		frmMochila.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmMochila.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("modelo");
		lblNewLabel.setBounds(10, 20, 52, 20);
		frmMochila.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("cantidad");
		lblNewLabel_1.setBounds(10, 50, 52, 20);
		frmMochila.getContentPane().add(lblNewLabel_1);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Sherman", "Faguo", "Aldo", "Suburban"}));
		comboBox.setBounds(75, 20, 118, 20);
		frmMochila.getContentPane().add(comboBox);
		
		textField = new JTextField();
		textField.setBounds(75, 50, 118, 18);
		frmMochila.getContentPane().add(textField);
		textField.setColumns(10);
		
		btnNewButton = new JButton("procesar");
		btnNewButton.setBounds(271, 20, 84, 20);
		btnNewButton.addActionListener(this);
		frmMochila.getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("Limpiar");
		btnNewButton_1.setBounds(271, 50, 84, 20);
		btnNewButton_1.addActionListener(this);
		frmMochila.getContentPane().add(btnNewButton_1);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 80, 384, 163);
		frmMochila.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
		
		txtrDecimal = new JTextArea();
		txtrDecimal.setBounds(12, 80, 382, 163);
		frmMochila.getContentPane().add(txtrDecimal);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnNewButton_1) {
			do_btnNewButton_1_actionPerformed(e);
		}
		if (e.getSource() == btnNewButton) {
			do_btnNewButton_actionPerformed(e);
		}
	}
	protected static void do_btnNewButton_actionPerformed(ActionEvent e) {
	}
	protected static void do_btnNewButton_1_actionPerformed(ActionEvent e) {
	}
}
