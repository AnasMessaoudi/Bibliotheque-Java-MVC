package View;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;

public class CreateBook extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField TitleField;
	private JTextField CatField;
	private JTextField AuthorField;
	private JTextField StockField;
	private JButton BackBtn;
	private JButton AddBookBtn;

	public JPanel getContentPane() {
		return contentPane;
	}

	public JTextField getTitleField() {
		return TitleField;
	}

	public JTextField getCatField() {
		return CatField;
	}

	public JTextField getAuthorField() {
		return AuthorField;
	}

	public JTextField getStockField() {
		return StockField;
	}

	public JButton getBackBtn() {
		return BackBtn;
	}

	public JButton getAddBookBtn() {
		return AddBookBtn;
	}

	/**
	 * Create the frame.
	 */
	public CreateBook() {
		setTitle("Book Creation");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 600, 400);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("                           Create Book");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel.setBounds(130, 33, 249, 25);
		contentPane.add(lblNewLabel);
		
		JLabel lblTitle = new JLabel("Title :");
		lblTitle.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblTitle.setBounds(50, 92, 80, 30);
		contentPane.add(lblTitle);
		
		JLabel lblCategorie = new JLabel("Categorie :");
		lblCategorie.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblCategorie.setBounds(50, 144, 80, 30);
		contentPane.add(lblCategorie);
		
		JLabel lblAuthor = new JLabel("Author :");
		lblAuthor.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblAuthor.setBounds(50, 190, 80, 30);
		contentPane.add(lblAuthor);
		
		JLabel lblStockQuantity = new JLabel("Stock quantity :");
		lblStockQuantity.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblStockQuantity.setBounds(50, 238, 100, 30);
		contentPane.add(lblStockQuantity);
		
		TitleField = new JTextField();
		TitleField.setBounds(157, 92, 377, 30);
		contentPane.add(TitleField);
		TitleField.setColumns(10);
		
		CatField = new JTextField();
		CatField.setColumns(10);
		CatField.setBounds(157, 144, 377, 30);
		contentPane.add(CatField);
		
		AuthorField = new JTextField();
		AuthorField.setColumns(10);
		AuthorField.setBounds(157, 190, 377, 30);
		contentPane.add(AuthorField);
		
		StockField = new JTextField();
		StockField.setColumns(10);
		StockField.setBounds(157, 238, 377, 30);
		contentPane.add(StockField);
		
		AddBookBtn = new JButton("Add Book");
		AddBookBtn.setFont(new Font("Tahoma", Font.PLAIN, 14));
		AddBookBtn.setBounds(434, 302, 100, 40);
		contentPane.add(AddBookBtn);
		
		BackBtn = new JButton("<-");
		BackBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		BackBtn.setBounds(10, 10, 69, 22);
		contentPane.add(BackBtn);

	}
}
