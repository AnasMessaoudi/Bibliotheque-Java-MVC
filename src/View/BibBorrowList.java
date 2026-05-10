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

public class BibBorrowList extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable contentTable;
	private JScrollPane js;
	private JButton SearchBtn; 
	private JTextField SearchField;
	private JButton BackBtn;
	private JButton ConfRetBtn;
	private JLabel lblNewLabel_1;
	/**
	 * Create the frame.
	 */
	public BibBorrowList() {
		setTitle("Borrow List");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setBounds(100, 100, 800, 600);
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		String[] columnNames = {"Id","Book id","User id","Book Title", "Username","Emprunt Date","Return Date"};
		DefaultTableModel emptyModel = new DefaultTableModel(columnNames, 0);
		
		contentTable = new JTable(emptyModel);
		contentTable.setFont(new Font("Tahoma", Font.PLAIN, 14));
		
		js = new JScrollPane(contentTable);
		js.setBounds(10, 152, 766, 286); 
		contentPane.add(js);
		
		JLabel lblNewLabel = new JLabel("Here is the list of all the borrowed books :");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel.setBounds(10, 49, 680, 50);
		contentPane.add(lblNewLabel);
		
		SearchField = new JTextField();
		SearchField.setFont(new Font("Tahoma", Font.PLAIN, 16));
		SearchField.setBounds(10, 109, 545, 33);
		contentPane.add(SearchField);
		SearchField.setColumns(10);
		
		SearchBtn = new JButton("Search");
		SearchBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		SearchBtn.setBounds(559, 109, 217, 33);
		contentPane.add(SearchBtn);
		BackBtn = new JButton("<-");
		BackBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		BackBtn.setBounds(10, 17, 69, 22);
		contentPane.add(BackBtn);
		
		ConfRetBtn = new JButton("Confirm Return");
		ConfRetBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		ConfRetBtn.setBounds(626, 460, 150, 42);
		contentPane.add(ConfRetBtn);
		
		lblNewLabel_1 = new JLabel("Note: You can search by typing the document or the user name inside the search field");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_1.setBounds(10, 460, 607, 42);
		contentPane.add(lblNewLabel_1);
	}
	public JButton getBackButton() {
		return BackBtn;
		
	}
	public JButton getConfRetBtn() {
		return ConfRetBtn;
		
	}
	public JTable getContentTable() {
		return contentTable;
	}
	public JScrollPane getJs() {
		return js;
	}
	public JTextField getSearchField() {
		return this.SearchField;
	}
	public JButton getSearchBtn() {
		return this.SearchBtn;
	}
	public void updateTable(DefaultTableModel model) {
		contentTable.setModel(model);
	}
}
