package dao;

import java.sql.*;
import java.time.LocalDate;
import java.util.*;
import Utils.SingletonConnection;
import model.Pret;
import model.Utilisateur;

public class PretDao implements Idao<Pret> {
	@Override
	public void add(Pret p) {
	    String query = "INSERT INTO pret (idAdherent, idDoc, dateEmprunt, dateRetour) VALUES (?, ?, ?, ?)";

	    try {
	        Connection c = SingletonConnection.getInstance();
	        PreparedStatement ps = c.prepareStatement(query);

	        ps.setInt(1, p.getIdUtilisateur());
	        ps.setInt(2, p.getIdDocument());
	        if (p.getDateEmprunt() != null) {
	            ps.setDate(3, new java.sql.Date(p.getDateEmprunt().getTime()));
	        } else {
	            ps.setDate(3, new java.sql.Date(System.currentTimeMillis()));
	        }
	        if (p.getDateRetour() != null) {
	            ps.setDate(4, new java.sql.Date(p.getDateRetour().getTime()));
	        } else {
	        	LocalDate dateRetour = LocalDate.now().plusMonths(1);
	        	System.out.println("Date Retour par defaut"+dateRetour);
	            ps.setDate(4, java.sql.Date.valueOf(dateRetour));
	        }
	        ps.executeUpdate();

	        System.out.println("Pret ajouté");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

    @Override
    public List<Pret> getAll() {
        List<Pret> list = new ArrayList<>();
        String query = "SELECT * FROM pret";

        try {
            Connection c = SingletonConnection.getInstance();
            PreparedStatement ps = c.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Pret p = new Pret();
                p.setId(rs.getInt("id"));
                p.setIdUtilisateur(rs.getInt("idAdherent"));
                p.setIdDocument(rs.getInt("idDoc"));
                p.setDateEmprunt(rs.getDate("dateEmprunt"));
                p.setDateRetour(rs.getDate("dateRetour"));
                list.add(p);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return list;
    }

    @Override
    public Pret findById(int id) {
        String query = "SELECT * FROM pret WHERE id=?";
        try {
            Connection c = SingletonConnection.getInstance();
            PreparedStatement ps = c.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Pret p = new Pret();
                p.setId(rs.getInt("id"));
                p.setIdUtilisateur(rs.getInt("idAdherent"));
                p.setIdDocument(rs.getInt("idDoc"));
                p.setDateEmprunt(rs.getDate("dateEmprunt"));
                p.setDateRetour(rs.getDate("dateRetour"));
                return p;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
    //jdida methode 
    public List<Pret> getAllById(Utilisateur u) {
        List<Pret> list = new ArrayList<>();
        String query = "SELECT * FROM pret where idAdherent = ?";
        try {
            Connection c = SingletonConnection.getInstance();
            PreparedStatement ps = c.prepareStatement(query);
            ps.setInt(1, u.getId());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Pret p = new Pret();
                p.setId(rs.getInt("id"));
                p.setIdUtilisateur(rs.getInt("idAdherent"));
                p.setIdDocument(rs.getInt("idDoc"));
                p.setDateEmprunt(rs.getDate("dateEmprunt"));
                p.setDateRetour(rs.getDate("dateRetour"));
                list.add(p);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return list;
    }

    @Override
    //3mlet machakel mn fazet el type Date
    public void update(Pret p) {
        String query = "UPDATE pret SET dateRetour=? WHERE id=?";

        try {
            Connection c = SingletonConnection.getInstance();
            PreparedStatement ps = c.prepareStatement(query);

            // ✅ SAFE null check
            if (p.getDateRetour() != null) {
                ps.setDate(1, new java.sql.Date(p.getDateRetour().getTime()));
            } else {
                ps.setDate(1, null); // or System date if you prefer
            }

            ps.setInt(2, p.getId());

            ps.executeUpdate();

            System.out.println("Pret updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Pret p) {
        String query = "DELETE FROM pret WHERE id=?";
        try {
            Connection c = SingletonConnection.getInstance();
            PreparedStatement ps = c.prepareStatement(query);
            ps.setInt(1, p.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}