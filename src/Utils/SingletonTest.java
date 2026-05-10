package Utils;

import dao.PretDao;
import dao.UtilisateurDao;
import model.Pret;

import java.awt.EventQueue;
import java.util.Date;
import java.util.List;
import View.Register;
import Control.LogController;
import Control.RegisterController;
import View.Log;

public class SingletonTest{
	public static void main(String[] args) {
	    UtilisateurDao dao = new UtilisateurDao();
	    Log view = new Log();
	    LogController Log_controller = new LogController(view, dao); 
	    view.setVisible(true);
		
	}
}