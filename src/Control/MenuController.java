package Control;
import dao.DocumentDao;
import dao.PretDao;
import dao.UtilisateurDao;
import model.Utilisateur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import View.AllBooksView;
import View.Inventory;
import View.Log;
import View.MenuAdherant;
public class MenuController {
	private Utilisateur u;
	private MenuAdherant m;
	public MenuController(MenuAdherant m,Utilisateur u) {
		this.m=m;
		this.u=u;
		this.initMenuController();
	}
	private void initMenuController() {
		m.getAllBooksBtn().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				//el interface elli bch nmchoulha hni faha lktob w button ta3 borrow 
				//bch ya3ml borrow lazmah ykoun 3ndah a9al mn 3 ktob fl inventory 
				//lazm nzid faza kan el date ta3 lyoum fatet el return date mta3 ktab lazm awl maya3ml login to5rejlah pop up faha reminder //hadhi bch tetbadel b7okm el returns ya3mlhom el biblio
				//bch yraja3 el ktab 
				m.dispose();
				AllBooksView b= new AllBooksView();
				DocumentDao doc = new DocumentDao();
				PretDao pd = new PretDao();
				AllBooksController bc = new AllBooksController(b, doc, u,pd);
				b.setVisible(true);
			}
		});
			m.getCheckInventoryBtn().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				JOptionPane.showMessageDialog(m, "Getting data to check the books in your inventory...");
				m.dispose();
				Inventory i = new Inventory();
				DocumentDao doc = new DocumentDao();
				PretDao pd = new PretDao();
				InventoryController ic = new InventoryController(i,u,doc,pd);
				i.setVisible(true);
			}
		});
//		m.getCheckHistory().addActionListener(new ActionListener() {
//			@Override
//			public void actionPerformed(ActionEvent e) {
//				JOptionPane.showMessageDialog(m, "Getting data to check your borrrow history...");
//				//lazm na3ml tableau jdid fih el ktob elli borrowahom lkol w fl requette sql na3ml b fazet el group by id 
//				//tableau feha el  id ta3 user wl ktab wl 
//			}
//		});
		m.getLogOutBtn().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(m, "Logging out in progress...");
				//hni ncheckou kanah ma3ndah 7atta ktab fel inventory bch ynajem yne7 el subscription
				//update baddeltha button ta3 logout mch unsubscribe ml banca 3l5tr el biblio houa elli yet7akem fel omour haki 
				//+ na77it el borrow history button 3l5tr lazmha yaser 5edma
				m.dispose();
				Log view = new Log();
				UtilisateurDao ud = new UtilisateurDao();
				LogController vc = new LogController(view, ud);
				view.setVisible(true);
			}
		});
		
	}
}
