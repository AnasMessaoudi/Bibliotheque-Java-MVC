package View;

import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

public class CheckSubsBib extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable contentTable;
	private JScrollPane js;
	private JButton SearchBtn; 
	private JTextField SearchField;
	private JButton BackBtn;

	/**
	 * Create the frame.
	 */
	public CheckSubsBib() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("Subscribers List");
		setBounds(100, 100, 800, 600);
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		String[] columnNames = {"Id","Username", "e-mail", "Books Held", "Phone Number"};
		DefaultTableModel emptyModel = new DefaultTableModel(columnNames, 0);
		
		contentTable = new JTable(emptyModel);
		contentTable.setFont(new Font("Tahoma", Font.PLAIN, 14));
		
		js = new JScrollPane(contentTable);
		js.setBounds(50, 120, 680, 364); 
		contentPane.add(js);
		JLabel lblNewLabel = new JLabel("            Here are all the subscribers");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel.setBounds(210, 27, 345, 50);
		contentPane.add(lblNewLabel);
		
		SearchField = new JTextField();
		SearchField.setFont(new Font("Tahoma", Font.PLAIN, 16));
		SearchField.setBounds(50, 77, 505, 33);
		contentPane.add(SearchField);
		SearchField.setColumns(10);
		
		SearchBtn = new JButton("Search");
		SearchBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		SearchBtn.setBounds(559, 77, 171, 33);
		contentPane.add(SearchBtn);
		
		BackBtn = new JButton("<-");
		BackBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		BackBtn.setBounds(10, 10, 69, 22);
		contentPane.add(BackBtn);
	}

	public JPanel getContentPane() {
		return contentPane;
	}

	public JTable getContentTable() {
		return contentTable;
	}

	public JScrollPane getJs() {
		return js;
	}

	public JButton getSearchBtn() {
		return SearchBtn;
	}

	public JTextField getSearchField() {
		return SearchField;
	}

	public JButton getBackBtn() {
		return BackBtn;
	}
	public void updateTable(DefaultTableModel model) {
		contentTable.setModel(model);
	}
}
