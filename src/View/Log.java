package View;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Font;

public class Log extends JFrame {
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField UserField;
	private JPasswordField PasswordField;
	private JButton ConfirmBtn;
	private JButton CancelBtn;
	private JButton	RegisterBtn;
	/**
	 * Create the frame.
	 */
	public Log() {
		this.setTitle("Login Menu");
		setFont(new Font("Dialog", Font.PLAIN, 24));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 600, 400);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		JLabel lblNewLabel = new JLabel("Log In");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel.setBounds(250, 10, 120, 40);
		contentPane.add(lblNewLabel);
		
		JLabel user = new JLabel("User_Name :");
		user.setFont(new Font("Tahoma", Font.PLAIN, 20));
		user.setBounds(64, 80, 156, 40);
		contentPane.add(user);
		
		UserField = new JTextField();
		UserField.setBounds(250, 80, 156, 40);
		contentPane.add(UserField);
		UserField.setColumns(10);
		
		JLabel pwd = new JLabel("Password :");
		pwd.setFont(new Font("Tahoma", Font.PLAIN, 20));
		pwd.setBounds(64, 160, 156, 30);
		contentPane.add(pwd);
		
		PasswordField = new JPasswordField();
		PasswordField.setBounds(250, 160, 156, 40);
		contentPane.add(PasswordField);
		PasswordField.setColumns(10);
		
		this.ConfirmBtn = new JButton("Confirm");
		ConfirmBtn.setBounds(200, 250, 110, 30);
		contentPane.add(ConfirmBtn);
		
		this.CancelBtn = new JButton("Cancel");
		CancelBtn.setBounds(320, 250, 110, 30);
		contentPane.add(CancelBtn);
		
		this.RegisterBtn = new JButton("Register");
		RegisterBtn.setBounds(470, 310, 110, 30);
		contentPane.add(RegisterBtn);
		
		JLabel lblNewLabel_3 = new JLabel("Don t have an account ?");
		lblNewLabel_3.setBounds(300, 317, 156, 16);
		contentPane.add(lblNewLabel_3);
	}
	
	public JTextField getUsernameField() { return UserField; }
	public JTextField getPasswordField() { return PasswordField; }
	public JButton getConfirmBtn() { return ConfirmBtn; }
	public JButton getCancelBtn() { return CancelBtn; }
	public JButton getRegisterBtn() { return RegisterBtn; }
}
