package Control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import View.AllBooksViewBiblio;
import View.BibBorrowList;
import View.CheckSubsBib;
import View.Log;
import View.MenuBibliothecaire;
import dao.DocumentDao;
import dao.PretDao;
import dao.UtilisateurDao;

public class MenuBibliothecaireController{
	private MenuBibliothecaire mb;
	public MenuBibliothecaireController(MenuBibliothecaire mb) {
		this.mb=mb;
		this.initController();
	}
	private void initController() {
		this.mb.getAllBooksBtn().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(mb, "Going to all books page...");	
				mb.dispose();
				AllBooksViewBiblio view = new AllBooksViewBiblio();
				DocumentDao d = new DocumentDao();
				AllBooksBiblioController mbc = new AllBooksBiblioController(view,d);
				view.setVisible(true);
			}
		});
		this.mb.getBorrowListBtn().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(mb, "Going to the borrow list page...");	
				mb.dispose();
				BibBorrowList bl= new BibBorrowList();
				DocumentDao d = new DocumentDao();
				UtilisateurDao ud = new UtilisateurDao();
				PretDao pd= new PretDao();
				BibBorrowListController bblc = new BibBorrowListController(bl,ud,d,pd);
				bl.setVisible(true);
			}
		});
		this.mb.getSubsListBtn().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(mb, "Going to the subscribers page...");	
				mb.dispose();
				CheckSubsBib csb = new CheckSubsBib();
				UtilisateurDao ud = new UtilisateurDao();
				PretDao pd = new PretDao();
				CheckSubsController csbc = new CheckSubsController(csb,ud,pd);
				csb.setVisible(true);
			}
		});
		mb.getLogOutBtn().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(mb, "Logging out in progress...");
				//hni ncheckou kanah ma3ndah 7atta ktab fel inventory bch ynajem yne7 el subscription
				//update baddeltha button ta3 logout mch unsubscribe ml banca 3l5tr el biblio houa elli yet7akem fel omour haki 
				//+ na77it el borrow history button 3l5tr lazmha yaser 5edma
				mb.dispose();
				Log view = new Log();
				UtilisateurDao ud = new UtilisateurDao();
				LogController vc = new LogController(view, ud);
				view.setVisible(true);
			}
		});
	}
}
