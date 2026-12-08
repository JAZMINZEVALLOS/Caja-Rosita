package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.DefaultComboBoxModel;

public class ejercicio02 {

	private JFrame frmLibreria;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JComboBox comboBox;
	private JTextField textField;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ejercicio02 window = new ejercicio02();
					window.frmLibreria.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public ejercicio02() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmLibreria = new JFrame();
		frmLibreria.setTitle("Libreria");
		frmLibreria.setBounds(100, 100, 450, 300);
		frmLibreria.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmLibreria.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Marca");
		lblNewLabel.setBounds(25, 10, 51, 12);
		frmLibreria.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("New label");
		lblNewLabel_1.setBounds(25, 36, 57, 12);
		frmLibreria.getContentPane().add(lblNewLabel_1);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Stanford", "Alpha", "Loro", "Justus", "Collage"}));
		comboBox.setBounds(91, 6, 105, 20);
		frmLibreria.getContentPane().add(comboBox);
		
		textField = new JTextField();
		textField.setBounds(91, 36, 105, 18);
		frmLibreria.getContentPane().add(textField);
		textField.setColumns(10);
		
		btnNewButton = new JButton("New button");
		btnNewButton.setBounds(317, 10, 84, 20);
		frmLibreria.getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("New button");
		btnNewButton_1.setBounds(317, 32, 84, 20);
		frmLibreria.getContentPane().add(btnNewButton_1);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 68, 416, 185);
		frmLibreria.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
	}
}
