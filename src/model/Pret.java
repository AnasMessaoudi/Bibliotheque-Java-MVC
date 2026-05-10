package model;

import java.util.Date;

public class Pret {
    private int id; // Auto increment
    private int idUtilisateur;
    private int idDocument;
    private Date dateEmprunt;
    private Date dateRetour;
    public Pret(int idUtilisateur, int idDocument, Date DateEmprunt, Date DateRetour) {
    	// on va incrementer id automatiquement dans le base donner
        this.idUtilisateur = idUtilisateur;
        this.idDocument = idDocument;
        this.dateEmprunt = DateEmprunt;
        this.dateRetour = DateRetour;
    }
    public Pret() {
		// TODO Auto-generated constructor stub
	}
	public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(int idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }

    public int getIdDocument() {
        return idDocument;
    }

    public void setIdDocument(int idDocument) {
        this.idDocument = idDocument;
    }

    public Date getDateEmprunt() {
        return dateEmprunt;
    }

    public void setDateEmprunt(Date dateEmprunt) {
        this.dateEmprunt = dateEmprunt;
    }

    public Date getDateRetour() {
        return dateRetour;
    }

    public void setDateRetour(Date dateRetour) {
        this.dateRetour = dateRetour;
    }
}