package Control;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import View.AllBooksView;
import View.Inventory;
import View.MenuAdherant;
import dao.DocumentDao;
import dao.PretDao;
import model.Document;
import model.Pret;
import model.Utilisateur;
public class InventoryController {
	private Utilisateur u;
	private DocumentDao docdao;
	private PretDao pdao;
	private Inventory view;
	public InventoryController(Inventory view,Utilisateur u, DocumentDao docdao, PretDao pdao) {
		this.u = u;
		this.docdao = docdao;
		this.pdao = pdao;
		this.view=view;
		this.init();
	}
	private void load(String c) {
		String[] columnNames = {"Id" ,"Title", "Author", "Categorie", "In Stock","Return Date"};
		List<Pret> prets = pdao.getAllById(u);
		DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
			
		if( prets==null ||prets.isEmpty())
			JOptionPane.showMessageDialog(view, "You have no books yet !");
		else{
			for (Pret pret : prets) {
				Document doc = docdao.findById(pret.getIdDocument());
				if(doc.getTitre().toLowerCase().contains(c)) {
				Object[] rowData = {
					doc.getId(),
					doc.getTitre(), 
					doc.getAuteur(), 
					doc.getCategorie(), 
					doc.getEnStock() ,
					pret.getDateRetour()
				};
				tableModel.addRow(rowData);
			}
			}
		}
		view.updateTable(tableModel);
	}
	private void init() {
		this.view.getBackButton().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				view.dispose();
				MenuAdherant m = new MenuAdherant();
				MenuController mc = new MenuController(m,u);
				m.setVisible(true);
			}
		});
		load("");
		this.view.getSearchBtn().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				load(view.getSearchField().getText().toLowerCase());
			}
		});
	}

	
}
