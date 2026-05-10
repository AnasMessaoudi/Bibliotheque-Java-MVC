package View;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AllBooksViewBiblio extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable contentTable;
	private JScrollPane js;
	private JButton btnAdd;
	private JButton btnDelete;
	private JButton btnSearch;
	private JTextField txtSearch;
	private JButton UpdateBookBtn;
	private JButton BackBtn;

	public AllBooksViewBiblio() {
		setTitle("Librarian Dashboard - Manage Books");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		String[] columnNames = {"ID", "Title", "Author", "Categorie", "In Stock"};
		DefaultTableModel emptyModel = new DefaultTableModel(columnNames, 0);
		
		contentTable = new JTable(emptyModel);
		js = new JScrollPane(contentTable);
		js.setBounds(50, 150, 680, 300); 
		contentPane.add(js);
		
		JLabel lblTitle = new JLabel("Manage the Books in the Library");
		lblTitle.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblTitle.setBounds(204, 60, 400, 30);
		contentPane.add(lblTitle);

		txtSearch = new JTextField();
		txtSearch.setBounds(50, 110, 539, 30);
		contentPane.add(txtSearch);
		
		btnSearch = new JButton("Search");
		btnSearch.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnSearch.setBounds(599, 110, 131, 30);
		contentPane.add(btnSearch);

		btnAdd = new JButton("Add Book");
		btnAdd.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnAdd.setBounds(420, 460, 150, 40);
		contentPane.add(btnAdd);
		
		btnDelete = new JButton("Delete Book");
		btnDelete.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnDelete.setBounds(580, 460, 150, 40);
		contentPane.add(btnDelete);
		
		UpdateBookBtn = new JButton("Update Book");
		UpdateBookBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		UpdateBookBtn.setBounds(260, 460, 150, 40);
		contentPane.add(UpdateBookBtn);
		BackBtn = new JButton("<-");
		BackBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		BackBtn.setBounds(10, 17, 69, 22);
		contentPane.add(BackBtn);
	}
	public JButton getBackButton() {
		return BackBtn;
	}
	public JTable getContentTable() { return contentTable; }
	public JButton getBtnAdd() { return btnAdd; }
	public JButton getBtnDelete() { return btnDelete; }
	public JButton getBtnSearch() { return btnSearch; }
	public JTextField getTxtSearch() { return txtSearch; }
	public JButton getUpdateBookBtn() {return UpdateBookBtn;}
	public void updateTable(DefaultTableModel model) {
		contentTable.setModel(model);
	}
}