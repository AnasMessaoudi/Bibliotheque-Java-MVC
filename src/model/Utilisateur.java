package model;

import java.util.*;

public class Utilisateur {
	private int id;
	private String nom;
	private String prenom;
	private String password;
	private String email;
	private int NumTel;
	private String Username;
	private String Role;
	public Utilisateur(int id, String nom, String prenom, String password, String email, int numTel, String username,String Role) {
		this.id = id;
		this.nom = nom;
		this.prenom = prenom;
		this.password = password;
		this.email = email;
		this.NumTel = numTel;
		this.Username = username;
		this.Role=Role;
	}
	
	public Utilisateur() {
		super();
	}

	public String getRole() {
		return Role;
	}
	public void setRole(String role) {
		Role = role;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getNumTel() {
		return NumTel;
	}
	public void setNumTel(int numTel) {
		NumTel = numTel;
	}
	public String getUsername() {
		return Username;
	}
	public void setUsername(String username) {
		Username = username;
	}
	@Override
	public String toString() {
		return "Utilisateur [id=" + id + ", nom=" + nom + ", prenom=" + prenom + ", password=" + password + ", email="
				+ email + ", NumTel=" + NumTel + ", Username=" + Username + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(NumTel, Username, email, id, nom, password, prenom);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Utilisateur other = (Utilisateur) obj;
		return NumTel == other.NumTel && Objects.equals(Username, other.Username) && Objects.equals(email, other.email)
				&& id == other.id && Objects.equals(nom, other.nom) && Objects.equals(password, other.password)
				&& Objects.equals(prenom, other.prenom);
	}
}
