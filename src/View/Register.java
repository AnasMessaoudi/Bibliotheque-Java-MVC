package View;

import java.awt.EventQueue;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ComboBoxModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.JScrollPane;
import javax.swing.JComboBox;
import java.awt.Font;
import javax.swing.JLabel;

public class Register extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JComboBox UserRole;
	private JTextField UserName;
	private JTextField FirstName;
	private JTextField LastName;
	private JTextField E_mail;
	private JTextField PasswordField;
	private JTextField PhoneNumber;
	private JButton ConfirmBtn;
	private JButton CancelBtn;
	private JButton BackBtn;
	/**
	 * Launch the application.
	 */

	/**
	 * Create the frame.
	 */
	public Register() {
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setTitle("Register Menu");
		this.setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		this.setContentPane(contentPane);
		contentPane.setLayout(null);
		String Roles[]= {"Adherant","Bibliothecaire"};
		this.UserRole = new JComboBox(Roles);
		UserRole.setFont(new Font("Tahoma", Font.PLAIN, 18));
		UserRole.setBounds(360, 192, 180, 30);
		contentPane.add(UserRole);
		JLabel lblNewLabel = new JLabel("Role :");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel.setBounds(200, 192, 112, 30);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("User Name  *:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1.setBounds(200, 30, 130, 30);
		contentPane.add(lblNewLabel_1);
		
		UserName = new JTextField();
		UserName.setBounds(360, 30, 180, 30);
		contentPane.add(UserName);
		UserName.setColumns(10);
		
		ConfirmBtn = new JButton("Confirm");
		ConfirmBtn.setFont(new Font("Tahoma", Font.PLAIN, 18));
		ConfirmBtn.setBounds(243, 477, 130, 30);
		contentPane.add(ConfirmBtn);
		
		CancelBtn = new JButton("Cancel");
		CancelBtn.setFont(new Font("Tahoma", Font.PLAIN, 18));
		CancelBtn.setBounds(383, 477, 130, 30);
		contentPane.add(CancelBtn);
		
		JLabel lblNewLabel_1_1 = new JLabel("First Name *:");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1_1.setBounds(200, 84, 130, 30);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Last Name :");
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1_2.setBounds(200, 140, 112, 30);
		contentPane.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_3 = new JLabel("E-mail :");
		lblNewLabel_1_3.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1_3.setBounds(200, 250, 112, 30);
		contentPane.add(lblNewLabel_1_3);
		
		FirstName = new JTextField();
		FirstName.setColumns(10);
		FirstName.setBounds(360, 84, 180, 30);
		contentPane.add(FirstName);
		
		LastName = new JTextField();
		LastName.setColumns(10);
		LastName.setBounds(360, 140, 180, 30);
		contentPane.add(LastName);
		
		E_mail = new JTextField();
		E_mail.setColumns(10);
		E_mail.setBounds(360, 250, 180, 30);
		contentPane.add(E_mail);
		
		JLabel lblNewLabel_1_3_1 = new JLabel("Password  *:");
		lblNewLabel_1_3_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1_3_1.setBounds(200, 310, 112, 30);
		contentPane.add(lblNewLabel_1_3_1);
		
		PasswordField = new JTextField();
		PasswordField.setColumns(10);
		PasswordField.setBounds(360, 310, 180, 30);
		contentPane.add(PasswordField);
		
		JLabel lblNewLabel_1_3_1_1 = new JLabel("Phone Number  *:");
		lblNewLabel_1_3_1_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1_3_1_1.setBounds(200, 376, 150, 30);
		contentPane.add(lblNewLabel_1_3_1_1);
		
		PhoneNumber = new JTextField();
		PhoneNumber.setColumns(10);
		PhoneNumber.setBounds(360, 376, 180, 30);
		contentPane.add(PhoneNumber);
		
		BackBtn = new JButton("<-");
		BackBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		BackBtn.setBounds(0, 10, 69, 22);
		contentPane.add(BackBtn);
		
	}

	public JPanel getContentPane() {
		return contentPane;
	}

	public JComboBox getUserRole() {
		return UserRole;
	}

	public JTextField getUserName() {
		return UserName;
	}

	public JTextField getFirstName() {
		return FirstName;
	}

	public JTextField getLastName() {
		return LastName;
	}

	public JTextField getE_mail() {
		return E_mail;
	}

	public JTextField getPasswordField() {
		return PasswordField;
	}

	public JTextField getPhoneNumber() {
		return PhoneNumber;
	}

	public JButton getConfirmBtn() {
		return ConfirmBtn;
	}

	public JButton getCancelBtn() {
		return CancelBtn;
	}
	public JButton getBackBtn() {
		return BackBtn;
	}
}
