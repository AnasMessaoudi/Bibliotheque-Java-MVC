package model;

import java.util.Objects;

public class Document {
	private int id;
	private String titre;
	private String auteur;
	private String Categorie;
	private int EnStock;//quantite present dans le stock de cette livre
	public Document(int id, String titre, String auteur, String categorie, int enStock) {
		this.id = id;
		this.titre = titre;
		this.auteur = auteur;
		Categorie = categorie;
		EnStock = enStock;
	}
	public Document() {
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitre() {
		return titre;
	}
	public void setTitre(String titre) {
		this.titre = titre;
	}
	public String getAuteur() {
		return auteur;
	}
	public void setAuteur(String auteur) {
		this.auteur = auteur;
	}
	public String getCategorie() {
		return Categorie;
	}
	public void setCategorie(String categorie) {
		Categorie = categorie;
	}
	public int getEnStock() {
		return EnStock;
	}
	public void setEnStock(int enStock) {
		EnStock = enStock;
	}
	@Override
	public int hashCode() {
		return Objects.hash(Categorie, EnStock, auteur, id, titre);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Document other = (Document) obj;
		return Objects.equals(Categorie, other.Categorie) && EnStock == other.EnStock
				&& Objects.equals(auteur, other.auteur) && id == other.id && Objects.equals(titre, other.titre);
	}
	@Override
	public String toString() {
		return "Document [id=" + id + ", titre=" + titre + ", auteur=" + auteur + ", Categorie=" + Categorie
				+ ", EnStock=" + EnStock + "]";
	}	
}
