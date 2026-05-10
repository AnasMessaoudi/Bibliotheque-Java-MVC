package Control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import View.BibBorrowList;
import View.MenuBibliothecaire;
import dao.DocumentDao;
import dao.PretDao;
import dao.UtilisateurDao;
import model.Document;
import model.Pret;
import model.Utilisateur;

public class BibBorrowListController {
	private UtilisateurDao udao;
	private DocumentDao docdao;
	private PretDao pdao;
	private BibBorrowList view;
	public BibBorrowListController(BibBorrowList view,UtilisateurDao udao, DocumentDao docdao, PretDao pdao) {
		this.view=view;
		this.udao=udao;
		this.docdao=docdao;
		this.pdao=pdao;
		this.initController();
	}
	private void load(String c) {
		String[] columnNames = {"Id","Book id","User id","Book Title", "Username","Emprunt Date","Return Date"};
		List<Pret> prets = pdao.getAll();
		DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
		if( prets==null ||prets.isEmpty())
			JOptionPane.showMessageDialog(view, "There are no borrows !");
		else{
			for (Pret pret : prets) {
				Document doc = docdao.findById(pret.getIdDocument());
				Utilisateur u = udao.findById(pret.getIdUtilisateur());
				if(doc.getTitre().toLowerCase().contains(c)||u.getNom().toLowerCase().contains(c)) {
				Object[] rowData = {
					pret.getId(),
					doc.getId(), 
					u.getId(), 
					doc.getTitre(), 
					u.getUsername() ,
					pret.getDateEmprunt(),
					pret.getDateRetour()
				};
				tableModel.addRow(rowData);
			}
			}
		}
		view.updateTable(tableModel);
	}
	private void initController() {
		load("");
		view.getSearchBtn().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				load(view.getSearchField().getText().toLowerCase());
			}
		});
		view.getConfRetBtn().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				handleConfRet();
			}	
		});
		view.getBackButton().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				view.dispose();
				MenuBibliothecaire mb = new MenuBibliothecaire();
				MenuBibliothecaireController mbc = new MenuBibliothecaireController(mb);
				mb.setVisible(true);
			}
		});
	}
	private void handleConfRet() {
		// TODO Auto-generated method stub
		int selectedRow = view.getContentTable().getSelectedRow();
		if (selectedRow == -1) {
			JOptionPane.showMessageDialog(view, "Select a book to delete.", "Error", JOptionPane.WARNING_MESSAGE);
			return;
		}
		int confirm = JOptionPane.showConfirmDialog(view, "Are you sure about that ?", "Confirm", JOptionPane.YES_NO_OPTION);
		//hni kan bch ta3ml fazet el borro< history tabda t7ot el pret elli tetfasa5 fi el tableau el jdid elli ta3mla
		if (confirm == JOptionPane.YES_OPTION) {
			int pretId = (int) view.getContentTable().getValueAt(selectedRow, 0);
			int docId = (int) view.getContentTable().getValueAt(selectedRow, 1);
			//ma3mltch wa7da lel user 3l5tr ne7sboulah bl length mta3 el pretDao.getAllBYId();
			Pret pd = new Pret();
			Document dc = docdao.findById(docId);
			dc.setEnStock(dc.getEnStock()+1);
			docdao.update(dc);
			pd.setId(pretId); 
			pdao.delete(pd); 
			JOptionPane.showMessageDialog(view, "Book Returned !");
			load("");
			view.getSearchField().setText("");
		}
	}
}
