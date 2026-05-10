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
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MenuBibliothecaire extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton AllBooksBtn;
	private JButton BorrowListBtn;
	private JButton SubsListBtn;
	private JButton LogOutBtn;
	/**
	 * Launch the application.
	 */
	/**
	 * Create the frame.
	 */
	public MenuBibliothecaire() {
		setFont(new Font("Dialog", Font.PLAIN, 20));
		setTitle("Menu Bibliothecaire");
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
		AllBooksBtn.setBounds(283, 20, 220, 45);
		contentPane.add(AllBooksBtn);
		
		BorrowListBtn = new JButton("Check Borrow List");
		BorrowListBtn.setFont(new Font("Tahoma", Font.PLAIN, 18));
		BorrowListBtn.setBounds(283, 100, 220, 45);
		contentPane.add(BorrowListBtn);
		
		SubsListBtn = new JButton("Check subscribers list");
		SubsListBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		SubsListBtn.setFont(new Font("Tahoma", Font.PLAIN, 18));
		SubsListBtn.setBounds(283, 175, 220, 45);
		contentPane.add(SubsListBtn);
		
		LogOutBtn = new JButton("Log Out");
		LogOutBtn.setFont(new Font("Tahoma", Font.PLAIN, 18));
		LogOutBtn.setBounds(283, 250, 220, 45);
		contentPane.add(LogOutBtn);
	

	}
	public JButton getAllBooksBtn() {
		return AllBooksBtn;
	}
	public JButton getBorrowListBtn() {
		return BorrowListBtn;
	}
	public JButton getSubsListBtn() {
		return SubsListBtn;
	}
	public JButton getLogOutBtn() {
		return LogOutBtn;
	}
}
