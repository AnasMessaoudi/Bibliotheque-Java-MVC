package Control;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;
import model.Utilisateur;
import View.Log;
import View.Register;
import dao.UtilisateurDao;
public class RegisterController {
	private Register reg;
	private UtilisateurDao u;
	//zid check 3al username kan mawjoud fl db wala la
	public RegisterController(Register r,UtilisateurDao u) {
		this.reg=r;
		this.u=u;
		this.initController();
	}

	private void initController() {
		reg.getConfirmBtn().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleRegister();
            }
        });
		reg.getCancelBtn().addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				reg.getUserName().setText("");
				reg.getPasswordField().setText("");
				reg.getE_mail().setText("");
				reg.getLastName().setText("");
				reg.getFirstName().setText("");
				reg.getPhoneNumber().setText("");
			}
		});
		reg.getBackBtn().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				reg.dispose();
			    Log log = new Log();
			    LogController l = new LogController(log, u);
			    log.setVisible(true);
			}
		});
		
	}
	private void handleRegister() {
	    String username = reg.getUserName().getText();
	    String password = reg.getPasswordField().getText();
	    String firstName = reg.getFirstName().getText();
	    String lastName = reg.getLastName().getText();
	    String email = reg.getE_mail().getText();
	    String phoneText = reg.getPhoneNumber().getText();
	    if (username.isEmpty() || password.isEmpty() || firstName.isEmpty()||phoneText.isEmpty()) {
	        JOptionPane.showMessageDialog(reg, "Must Fill the Fields containing * .", "Error", JOptionPane.WARNING_MESSAGE);
	        return;
	    }
	    int phoneNumber = 0;
	    try {
	        phoneNumber = Integer.parseInt(phoneText);
	    } catch (NumberFormatException ex) {
	        JOptionPane.showMessageDialog(reg, "Phone number must contain numbers only.", "format Error", JOptionPane.ERROR_MESSAGE);
	        reg.getPhoneNumber().setText("");
	        return; 
	    }
 //creating the user and adding it to the db
	    Utilisateur NewUser = new Utilisateur();
	    NewUser.setNom(firstName);
	    NewUser.setPrenom(lastName);
	    NewUser.setPassword(password);
	    NewUser.setUsername(username);
	    NewUser.setEmail(email);
	    NewUser.setNumTel(phoneNumber); 
	    NewUser.setRole(reg.getUserRole().getSelectedItem().toString());
	    u.add(NewUser);
	    
	    //show this text then go to the login interface
	    JOptionPane.showMessageDialog(reg, "Account created Successfully ! Redirecting login page...");
	    reg.dispose();
	    Log log = new Log();
	    LogController l = new LogController(log, u);
	    log.setVisible(true);
	}
}
