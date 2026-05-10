package View;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import javax.swing.JLabel;
import java.awt.GridLayout;
import javax.swing.BoxLayout;
import javax.swing.SpringLayout;
import javax.swing.JButton;

public class MenuAdherant extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton AllBooksBtn;
	private JButton CheckInventoryBtn;
	private JButton LogOutBtn;
	/**
	 * Launch the application.
	 */
	/**
	 * Create the frame.
	 */
	public MenuAdherant() {
		setFont(new Font("Dialog", Font.PLAIN, 20));
		setTitle("Menu ");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100,600, 400);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Choose an option :");
		lblNewLabel.setBounds(25, 140, 189, 45);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
		contentPane.add(lblNewLabel);
		
		AllBooksBtn = new JButton("Check all Books");
		AllBooksBtn.setFont(new Font("Tahoma", Font.PLAIN, 18));
		AllBooksBtn.setBounds(283, 60, 172, 45);
		contentPane.add(AllBooksBtn);
		
		CheckInventoryBtn = new JButton("Check inventory ");
		CheckInventoryBtn.setFont(new Font("Tahoma", Font.PLAIN, 18));
		CheckInventoryBtn.setBounds(283, 140, 172, 45);
		contentPane.add(CheckInventoryBtn);
		
		LogOutBtn = new JButton("Log Out");
		LogOutBtn.setFont(new Font("Tahoma", Font.PLAIN, 18));
		LogOutBtn.setBounds(283, 220, 172, 45);
		contentPane.add(LogOutBtn);
	}
	public JButton getAllBooksBtn() {
		return AllBooksBtn;
	}
	public JButton getCheckInventoryBtn() {
		return CheckInventoryBtn;
	}
	public JButton getLogOutBtn() {
		return LogOutBtn;
	}
}
