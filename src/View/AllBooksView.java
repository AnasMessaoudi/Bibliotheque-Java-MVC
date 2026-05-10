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
import com.toedter.calendar.JDateChooser;
public class AllBooksView extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable contentTable;
	private JScrollPane js;
	private JButton BorrowBtn;
	private JButton SearchBtn; 
	private JTextField SearchField;
	private JDateChooser ReturnDateChooser;
	private JButton BackBtn;

	public AllBooksView() {
		setTitle("All Books");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		String[] columnNames = {"Id","Title", "Author", "Categorie", "In Stock"};
		DefaultTableModel emptyModel = new DefaultTableModel(columnNames, 0);
		
		contentTable = new JTable(emptyModel);
		contentTable.setFont(new Font("Tahoma", Font.PLAIN, 14));
		
		js = new JScrollPane(contentTable);
		js.setBounds(50, 120, 680, 300); 
		contentPane.add(js);
		
		BorrowBtn = new JButton("Borrow");
		BorrowBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		BorrowBtn.setBounds(581, 500, 151, 40);
		contentPane.add(BorrowBtn);
		
		JLabel lblNewLabel = new JLabel("Select one book to borrow :");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel.setBounds(50, 25, 680, 50);
		contentPane.add(lblNewLabel);
		
		SearchField = new JTextField();
		SearchField.setFont(new Font("Tahoma", Font.PLAIN, 16));
		SearchField.setBounds(50, 77, 505, 33);
		contentPane.add(SearchField);
		SearchField.setColumns(10);
		
		JLabel lblReturnDate = new JLabel("Return Date:");
		lblReturnDate.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblReturnDate.setBounds(50, 440, 150, 30);
		contentPane.add(lblReturnDate);
		
		ReturnDateChooser = new JDateChooser();
		ReturnDateChooser.setBounds(200, 440, 150, 30);
		contentPane.add(ReturnDateChooser);
		
		SearchBtn = new JButton("Search");
		SearchBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		SearchBtn.setBounds(559, 77, 171, 33);
		contentPane.add(SearchBtn);
		
		BackBtn = new JButton("<-");
		BackBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		BackBtn.setBounds(10, 10, 69, 22);
		contentPane.add(BackBtn);
	}

	public JTable getContentTable() {
		return contentTable;
	}
	public JButton getBackButton() {
		return BackBtn;
		
	}

	public JScrollPane getJs() {
		return js;
	}
	public JButton getBorrowBtn() {
		return this.BorrowBtn;
	}
	public JTextField getSearchField() {
		return this.SearchField;
	}
	public JButton getSearchBtn() {
		return this.SearchBtn;
	}
	public JDateChooser getReturnDateChooser() {
	    return this.ReturnDateChooser;
	}
	public void updateTable(DefaultTableModel model) {
		contentTable.setModel(model);
	}
}