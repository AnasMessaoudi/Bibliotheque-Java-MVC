package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Utils.SingletonConnection;
import model.Adherant;
import model.Bibliothecaire;
import model.Utilisateur;

public class UtilisateurDao implements Idao<Utilisateur> {
	@Override
	public Utilisateur findById(int id) {
		String query= "Select * from utilisateur where id = ?";
		Connection c = SingletonConnection.getInstance();
		try {
			PreparedStatement ps = c.prepareStatement(query);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				System.out.println("Utilisateur avec Id :"+ id);
				System.out.println("Nom : "+rs.getString("nom")+" Role :"+rs.getString("role"));
				String role = rs.getString("role");
				if(role.equalsIgnoreCase("adherant")) {
					Adherant a = new Adherant();
					a.setId(id);
					a.setNom(rs.getString("nom"));
					a.setRole(role);
					a.setNumTel(rs.getInt("numtel"));
					a.setEmail(rs.getString("email"));
					a.setPassword(rs.getString("password"));
					a.setUsername(rs.getString("username"));
					a.setPrenom(rs.getString("prenom"));
					return a;
				}
				else {
					Bibliothecaire a = new Bibliothecaire();
					a.setId(id);
					a.setNom(rs.getString("nom"));
					a.setRole(role);
					a.setNumTel(rs.getInt("numtel"));
					a.setEmail(rs.getString("email"));
					a.setPassword(rs.getString("password"));
					a.setUsername(rs.getString("username"));
					a.setPrenom(rs.getString("prenom"));
					return a;
				}
				
			}
		}
		catch(SQLException e) {
			System.out.println(e.getMessage());
		}
		return null;
	}
	public Utilisateur authenticate(String username, String password) {
	    String query = "SELECT * FROM utilisateur WHERE username = ? AND password = ?";
	    Connection c = SingletonConnection.getInstance();
	    
	    try {
	        PreparedStatement ps = c.prepareStatement(query);
	        ps.setString(1, username);
	        ps.setString(2, password);
	        
	        ResultSet rs = ps.executeQuery();
	        if(rs.next()) {
	            String role = rs.getString("role");
	            Utilisateur user = role.equalsIgnoreCase("adherant") ? new Adherant() : new Bibliothecaire();
	            
	            user.setId(rs.getInt("id"));
	            user.setNom(rs.getString("nom"));
	            user.setRole(role);
	            user.setNumTel(rs.getInt("numtel"));
	            user.setEmail(rs.getString("email"));
	            user.setPassword(rs.getString("password"));
	            user.setUsername(rs.getString("username"));
	            user.setPrenom(rs.getString("prenom"));
	            
	            return user; 
	        }
	    } catch (SQLException e) {
	        System.out.println("Erreur d'authentification: " + e.getMessage());
	    }
	    return null;
	}
	@Override
	public List<Utilisateur> getAll() {
		List<Utilisateur> list = new ArrayList<>(); 
		String query= "Select * from utilisateur;";
		Connection c = SingletonConnection.getInstance();
		try {
			PreparedStatement ps= c.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				String role = rs.getString("role");
				Utilisateur a = role.equalsIgnoreCase("adherant") ? new Adherant():
					new Bibliothecaire();
					a.setId(rs.getInt("id"));
					a.setNom(rs.getString("nom"));
					a.setRole(role);
					a.setNumTel(rs.getInt("numtel"));
					a.setEmail(rs.getString("email"));
					a.setPassword(rs.getString("password"));
					a.setUsername(rs.getString("username"));
					a.setPrenom(rs.getString("prenom"));
					list.add(a);
			}
		}
		catch(SQLException e) {
			System.out.println(e.getMessage());
		}
		return list;
	}

	@Override
	public void update(Utilisateur u) {
	    String query = "UPDATE utilisateur SET nom=?, prenom=?, username=?, password=?, email=?, role=?, numtel=? WHERE id=?";
	    Connection c = SingletonConnection.getInstance();

	    try {
	        PreparedStatement ps = c.prepareStatement(query);

	        ps.setString(1, u.getNom());
	        ps.setString(2, u.getPrenom());
	        ps.setString(3, u.getUsername());
	        ps.setString(4, u.getPassword());
	        ps.setString(5, u.getEmail());
	        ps.setString(6, u.getRole());
	        ps.setInt(7, u.getNumTel());
	        ps.setInt(8, u.getId());

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Utilisateur mis à jour !");
	        } else {
	            System.out.println("Aucun utilisateur trouvé avec cet ID");
	        }

	    } catch (SQLException e) {
	        System.out.println(e.getMessage());
	    }
	}

	@Override
	public void add(Utilisateur u) {
	    String query = "INSERT INTO utilisateur (nom, prenom, username, password, email, role, numtel) VALUES (?, ?, ?, ?, ?, ?, ?)";
	    Connection c = SingletonConnection.getInstance();

	    try {
	        PreparedStatement ps = c.prepareStatement(query);

	        ps.setString(1, u.getNom());
	        ps.setString(2, u.getPrenom());
	        ps.setString(3, u.getUsername());
	        ps.setString(4, u.getPassword());
	        ps.setString(5, u.getEmail());
	        ps.setString(6, u.getRole());
	        ps.setInt(7, u.getNumTel());
	        ps.executeUpdate();
	        System.out.println("Utilisateur ajouté !");
	    } catch (SQLException e) {
	        System.out.println(e.getMessage());
	    }
	}

	@Override
	public void delete(Utilisateur u) {
	    String query = "DELETE FROM utilisateur WHERE id=?";
	    Connection c = SingletonConnection.getInstance();

	    try {
	        PreparedStatement ps = c.prepareStatement(query);
	        ps.setInt(1, u.getId());

	        int nbre = ps.executeUpdate();

	        if (nbre > 0) {
	            System.out.println("Utilisateur supprimé !");
	        } else {
	            System.out.println("Aucun utilisateur trouvé avec cet ID");
	        }

	    } catch (SQLException e) {
	        System.out.println(e.getMessage());
	    }
	}

}
