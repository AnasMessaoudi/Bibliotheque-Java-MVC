package Control;

import View.Log;
import View.MenuAdherant;
import View.MenuBibliothecaire;
import View.Register;
import dao.UtilisateurDao;
import model.Utilisateur;

import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LogController {
    private Log view;
    private UtilisateurDao dao;

    public LogController(Log view, UtilisateurDao dao) {
        this.view = view;
        this.dao = dao;
        this.initController();
    }

    private void initController() {
        // Confirm Button Action
        view.getConfirmBtn().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });
        // Cancel Button Action
        view.getCancelBtn().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                view.getUsernameField().setText("");
                view.getPasswordField().setText("");
            }
        });
        // Register Button Action
        view.getRegisterBtn().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(view, "Redirection vers la page d'inscription...");
             // Hide current view and open Registration View
                view.dispose();
                Register r = new Register();
                RegisterController rc = new RegisterController(r,dao);
                r.setVisible(true);
            }
        });
    }

    private void handleLogin() {
        String username = view.getUsernameField().getText();
        String password = view.getPasswordField().getText();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(view, "You must fill all the fields.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        // Verify if the user exists or not in the db
        Utilisateur user = dao.authenticate(username, password);
        
        if (user != null) {
            JOptionPane.showMessageDialog(view, "Welcome " + user.getPrenom() + " (" + user.getRole() + ")!", "Success", JOptionPane.INFORMATION_MESSAGE);
            view.dispose();
            if(user.getRole().equalsIgnoreCase("Adherant")) {
            	MenuAdherant menu = new MenuAdherant();
            	MenuController mc = new MenuController(menu,user);
            	menu.setVisible(true);
            }
            else {
            	//hni kamel el menu ta3 el bibliothecaire
            	MenuBibliothecaire menu = new MenuBibliothecaire();
            	MenuBibliothecaireController mbc = new MenuBibliothecaireController(menu);
            	menu.setVisible(true);
            }
        } else {
        	//if it dosent exist show this error:
            JOptionPane.showMessageDialog(view, "Wrong username or passowrd !", "Connexion error", JOptionPane.ERROR_MESSAGE);
        }
    }
}