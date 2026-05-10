package model;

import java.util.List;

public class Adherant extends Utilisateur {
	
	public Adherant() {
		super();
	}
	public Adherant(int id, String nom, String prenom, String password, String email, int numTel, String username, String Role) {
		super(id, nom, prenom, password, email, numTel, username,Role);
		
	}
	@Override
	public int hashCode() {
		return super.hashCode();
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		return true;
	}
	
}
