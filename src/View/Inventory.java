package View;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
public class Inventory extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable contentTable;
	private JScrollPane js;
	private JButton SearchBtn; 
	private JTextField SearchField;
	private JButton BackBtn;

	public Inventory() {
		setTitle("Inventory");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		String[] columnNames = {"Id","Title", "Author", "Categorie", "In Stock","Return Date"};
		DefaultTableModel emptyModel = new DefaultTableModel(columnNames, 0);
		
		contentTable = new JTable(emptyModel);
		contentTable.setFont(new Font("Tahoma", Font.PLAIN, 14));
		
		js = new JScrollPane(contentTable);
		js.setBounds(50, 168, 680, 150); 
		contentPane.add(js);
		
		JLabel lblNewLabel = new JLabel("Here are all the books that you have borrowed :");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel.setBounds(50, 49, 680, 50);
		contentPane.add(lblNewLabel);
		
		SearchField = new JTextField();
		SearchField.setFont(new Font("Tahoma", Font.PLAIN, 16));
		SearchField.setBounds(50, 109, 505, 33);
		contentPane.add(SearchField);
		SearchField.setColumns(10);
		
		SearchBtn = new JButton("Search");
		SearchBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		SearchBtn.setBounds(559, 109, 171, 33);
		contentPane.add(SearchBtn);
		
		JLabel lblNewLabel_1 = new JLabel("Note : you cannot exceed 3 borrows (you must return a book to borrow another when you reach 3 books in inventory)");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_1.setBounds(20, 436, 756, 38);
		contentPane.add(lblNewLabel_1);
		BackBtn = new JButton("<-");
		BackBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		BackBtn.setBounds(10, 17, 69, 22);
		contentPane.add(BackBtn);
	}
	public JButton getBackButton() {
		return BackBtn;
		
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