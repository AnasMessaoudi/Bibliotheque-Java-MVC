package Control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import View.AllBooksViewBiblio;
import View.CreateBook;
import View.MenuBibliothecaire;
import dao.DocumentDao;
import model.Document;

public class AllBooksBiblioController {
	private AllBooksViewBiblio view;
	private DocumentDao dao;
	
	public AllBooksBiblioController(AllBooksViewBiblio view, DocumentDao dao) {
		this.view = view;
		this.dao = dao;
		
		this.initController();
	}

	private void initController() {
		loadBooksData(""); 
		view.getBtnSearch().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String keyword = view.getTxtSearch().getText().toLowerCase();
				loadBooksData(keyword); 
			}
		});
		view.getUpdateBookBtn().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
					handleUpdate();
			}

			
		});
		view.getBtnDelete().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				handleDelete();
			}
		});

		view.getBtnAdd().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				handleAdd();
			}
		});
		view.getBackButton().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				view.dispose();
				MenuBibliothecaire mb = new MenuBibliothecaire();
				MenuBibliothecaireController mbc = new MenuBibliothecaireController(mb); 
				mb.setVisible(true);
				
			}
		});
	}
	private void loadBooksData(String searchKeyword) {
		
		List<Document> books = dao.getAll();
		String[] columnNames = {"ID", "Title", "Author", "Categorie", "In Stock"};
		DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
		
		if (books != null) {
			for (Document doc : books) {
				if (searchKeyword.isEmpty() || 
					doc.getTitre().toLowerCase().contains(searchKeyword)) {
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

	private void handleDelete() {
		int selectedRow = view.getContentTable().getSelectedRow();
		if (selectedRow == -1) {
			JOptionPane.showMessageDialog(view, "Select a book to delete.", "Error", JOptionPane.WARNING_MESSAGE);
			return;
		}
		int confirm = JOptionPane.showConfirmDialog(view, "Are you sure about that ?", "Confirm", JOptionPane.YES_NO_OPTION);
		if (confirm == JOptionPane.YES_OPTION) {
			int documentId = (int) view.getContentTable().getValueAt(selectedRow, 0);
			Document docToDelete = new Document();
			docToDelete.setId(documentId); 
			dao.delete(docToDelete); 
			JOptionPane.showMessageDialog(view, "Book deleted !");
			loadBooksData("");
		}
	}
	private void handleUpdate() {
		int selectedRow = view.getContentTable().getSelectedRow();
		if (view.getContentTable().isEditing()) {
	        view.getContentTable().getCellEditor().stopCellEditing();
	    }
		try {
		int id = (int) this.view.getContentTable().getValueAt(selectedRow, 0);
		String titre = (String) this.view.getContentTable().getValueAt(selectedRow, 1);
		String auteur = (String) this.view.getContentTable().getValueAt(selectedRow, 2);
		String categorie = (String) this.view.getContentTable().getValueAt(selectedRow, 3);
		int stock = Integer.parseInt(this.view.getContentTable().getValueAt(selectedRow, 4).toString());
		Document D = new Document(id,titre,auteur,categorie,stock);
		dao.update(D);
		JOptionPane.showMessageDialog(view, "Book updated successfully !");
		loadBooksData("");
		}catch(NumberFormatException e) {
			JOptionPane.showMessageDialog(view, "Type Mismatch", "Error", JOptionPane.WARNING_MESSAGE);
			return;
		}
		catch(IndexOutOfBoundsException e) {
			JOptionPane.showMessageDialog(view, "Updated item must be selected !", "Error", JOptionPane.WARNING_MESSAGE);
		}
		catch(Error e) {
			JOptionPane.showMessageDialog(view, "Cannot modify id !","Error",JOptionPane.WARNING_MESSAGE);
		}
	}
	private void handleAdd() {
		JOptionPane.showMessageDialog(view, "Redirecting to the Add Books window !!");
		view.dispose();
		CreateBook cb = new CreateBook();
		CreateBookController cbc = new CreateBookController(dao,cb);
		cb.setVisible(true);
	}
}