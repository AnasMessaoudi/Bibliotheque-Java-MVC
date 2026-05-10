package Control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.table.DefaultTableModel;

import View.CheckSubsBib;
import View.MenuBibliothecaire;
import dao.PretDao;
import dao.UtilisateurDao;
import model.Document;
import model.Pret;
import model.Utilisateur;

public class CheckSubsController {
	private CheckSubsBib view;
	private UtilisateurDao udao;
	private PretDao pdao;
	public CheckSubsController(CheckSubsBib view, UtilisateurDao udao, PretDao pdao) {
		super();
		this.view = view;
		this.udao = udao;
		this.pdao = pdao;
		this.initController();
	}
	private void load(String c) {
		List<Utilisateur> users = udao.getAll();
		String[] columnNames = {"Id","Username", "e-mail", "Books Held", "Phone Number"};
		DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
		if (users != null) {
			for (Utilisateur user : users) {
				if(user.getNom().toLowerCase().contains(c)) {
				List<Pret> prets = pdao.getAllById(user);
				Object[] rowData = {
					user.getId(),
					user.getUsername(), 
					user.getEmail(), 
					prets.size(), 
					user.getNumTel() 
				};
				tableModel.addRow(rowData);
			}
		}
		}
		view.updateTable(tableModel);
	}
	private void initController() {
		load("");
		view.getBackBtn().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				view.dispose();
				MenuBibliothecaire mb = new MenuBibliothecaire();
				MenuBibliothecaireController mbc = new MenuBibliothecaireController(mb);
				mb.setVisible(true);
			}
		});
		view.getSearchBtn().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				load(view.getSearchField().getText());	
			}
		});
	}
	
}
