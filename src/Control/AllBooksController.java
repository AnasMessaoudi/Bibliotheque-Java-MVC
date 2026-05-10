package Control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Date;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import View.AllBooksView;
import View.MenuAdherant;
import dao.DocumentDao;
import dao.PretDao;
import model.Document;
import model.Pret;
import model.Utilisateur;

public class AllBooksController {
	private AllBooksView view;
	private DocumentDao dao;
	private Utilisateur u;
	private PretDao pdao;
	
	public AllBooksController(AllBooksView view, DocumentDao dao,Utilisateur u,PretDao p) {
		this.u=u;
		this.view = view;
		this.dao = dao;
		this.pdao =p;
		this.initController();
	}
	private void load() {
		List<Document> books = dao.getAll();
		String[] columnNames = {"Id" ,"Title", "Author", "Categorie", "In Stock"};
		DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
		if (books != null) {
			for (Document doc : books) {
				Object[] rowData = {
					doc.getId(),
					doc.getTitre(), 
					doc.getAuteur(), 
					doc.getCategorie(), 
					doc.getEnStock() 
				};
				tableModel.addRow(rowData);
			}
		}
		view.updateTable(tableModel);
	}
	private void initController() {
		this.load();
		this.view.getBackButton().addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				view.dispose();
				MenuAdherant m = new MenuAdherant();
				MenuController mc = new MenuController(m,u);
				m.setVisible(true);
			}
			
		});
		this.view.getSearchField().addKeyListener(new KeyListener(){
			public void keyReleased(KeyEvent e) {
				filter();
			}
			@Override
			public void keyTyped(KeyEvent e) {
	
			}

			@Override
			public void keyPressed(KeyEvent e) {
				// TODO Auto-generated method stub
				
			}			
		});
		this.view.getSearchBtn().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				filter();
			}
		});
		this.view.getBorrowBtn().addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				int selectedRow = view.getContentTable().getSelectedRow();
				Date returnDate = view.getReturnDateChooser().getDate();
				if (selectedRow == -1) {
					JOptionPane.showMessageDialog(view, "You Must Select a Book to Confirm Borrowing!!!", "Error", JOptionPane.WARNING_MESSAGE);
					return;
				}
				int documentId = (int) view.getContentTable().getValueAt(selectedRow, 0);
				if((int) view.getContentTable().getValueAt(selectedRow, 4)!=0) {
					int confirm = JOptionPane.showConfirmDialog(view, "Are you sure about borrowing this document ?", "Confirmation", JOptionPane.YES_NO_OPTION);
					if (confirm == JOptionPane.YES_OPTION) {
						List<Pret> prets = pdao.getAllById(u);
						if(prets.size()>=3) {
							JOptionPane.showMessageDialog(view, "You already Have Borrowed 3 books you need to return at least one to continue !!");	
						}
						else {
							Document docToBorrow = new Document();
							docToBorrow.setId(documentId); 
							Pret p = new Pret();
							p.setIdDocument(documentId);;
							p.setIdUtilisateur(u.getId());
							p.setDateRetour(returnDate);
							pdao.add(p);
							if(p.getDateRetour()!=null)
								JOptionPane.showMessageDialog(view, "Borrowed Successfully ! Must Return before "+  p.getDateRetour());
							else {
								JOptionPane.showMessageDialog(view, "Borrowed Successfully ! Must Return in 30 days");	
							}
							//kamel fazet tna9es fl instock ba3d el borrow
							Document d = dao.findById(documentId);
							d.setEnStock(d.getEnStock()-1);
							dao.update(d);
							load();
						}
					}
					}
				else {
						JOptionPane.showMessageDialog(view, "Document is Out Of Stock ! Try again in another time. ","Error",JOptionPane.WARNING_MESSAGE);	
					}
				
			}
		});
	}
	private String getSearch() {
		return this.view.getSearchField().getText().toLowerCase();
	}
	private void filter() {
		String title=this.getSearch();
		List<Document> books = dao.getAll();
		String[] columnNames = {"Id","Title", "Author", "Categorie", "In Stock"};
		DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
		if (books != null) {
			for (Document doc : books) {
				if(title.isEmpty() || doc.getTitre().toLowerCase().contains(title) ) {
				Object[] rowData = {
						doc.getId(),
					doc.getTitre(), 
					doc.getAuteur(), 
					doc.getCategorie(), 
					doc.getEnStock() 
				};
				tableModel.addRow(rowData);
			}
		}
		}
		view.updateTable(tableModel);
	}
}