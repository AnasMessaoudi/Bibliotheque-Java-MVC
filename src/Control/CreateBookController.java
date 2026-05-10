package Control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

import View.AllBooksViewBiblio;
import View.CreateBook;
import dao.DocumentDao;
import model.Document;

public class CreateBookController {
	private DocumentDao dao;
	private CreateBook view;
	
	public CreateBookController(DocumentDao dao, CreateBook view) {
		this.dao = dao;
		this.view = view;
		this.initController();
	}
	
	private void initController() {
		view.getBackBtn().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				view.dispose();
				AllBooksViewBiblio abvb = new AllBooksViewBiblio();
				AllBooksBiblioController abvbc = new AllBooksBiblioController(abvb, dao);
				abvb.setVisible(true);
			}
		});	
		
		view.getAddBookBtn().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String title = view.getTitleField().getText().trim();
				String author = view.getAuthorField().getText().trim();
				String category = view.getCatField().getText().trim();
				String stockText = view.getStockField().getText().trim();
				if (title.isEmpty() || author.isEmpty() || category.isEmpty() || stockText.isEmpty()) {
					JOptionPane.showMessageDialog(view, "Please fill in all fields before adding a book!", "Missing Information", JOptionPane.WARNING_MESSAGE);
					return;
				}
				Document d = new Document();
				d.setAuteur(author);
				d.setCategorie(category);
				d.setTitre(title);
				try {
					Integer stock = Integer.parseInt(stockText);
					if (stock < 0) {
						JOptionPane.showMessageDialog(view, "Stock cannot be a negative number!", "Error", JOptionPane.WARNING_MESSAGE);
						view.getStockField().setText("");
						return;
					}
					d.setEnStock(stock);
				} catch(NumberFormatException ex) {
					JOptionPane.showMessageDialog(view, "Must fill the Stock Field with whole numbers only!", "Error", JOptionPane.WARNING_MESSAGE);
					view.getStockField().setText("");
					return;
				}
				dao.add(d);
				JOptionPane.showMessageDialog(view, "Book added successfully!", "Notification", JOptionPane.INFORMATION_MESSAGE);
				view.getTitleField().setText("");
				view.getAuthorField().setText("");
				view.getCatField().setText("");
				view.getStockField().setText("");
			}
		});
	}
}