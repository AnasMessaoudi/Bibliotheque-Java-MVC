package dao;

import java.sql.*;
import java.util.*;
import Utils.SingletonConnection;
import model.Document;

public class DocumentDao implements Idao<Document> {

    @Override
    public void add(Document d) {
        String query = "INSERT INTO document (titre, auteur, categorie, enStock) VALUES (?, ?, ?, ?)";
        try {
            Connection c = SingletonConnection.getInstance();
            PreparedStatement ps = c.prepareStatement(query);

            ps.setString(1, d.getTitre());
            ps.setString(2, d.getAuteur());
            ps.setString(3, d.getCategorie());
            ps.setInt(4, d.getEnStock());
            
            ps.executeUpdate();
            System.out.println("Document ajouté");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    @Override
    public Document findById(int id) {
        String query = "SELECT * FROM document WHERE id=?";
        try {
            Connection c = SingletonConnection.getInstance();
            PreparedStatement ps = c.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Document d = new Document();
                d.setId(rs.getInt("id"));
                d.setTitre(rs.getString("titre"));
                d.setAuteur(rs.getString("auteur"));
                d.setCategorie(rs.getString("categorie"));
                d.setEnStock(rs.getInt("enStock"));
                return d;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public List<Document> getAll() {
        List<Document> list = new ArrayList<>();
        String query = "SELECT * FROM document";

        try {
            Connection c = SingletonConnection.getInstance();
            PreparedStatement ps = c.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Document d = new Document();
                d.setId(rs.getInt("id"));
                d.setTitre(rs.getString("titre"));
                d.setAuteur(rs.getString("auteur"));
                d.setCategorie(rs.getString("categorie"));
                d.setEnStock(rs.getInt("enStock"));
                list.add(d);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return list;
    }

    @Override
    public void update(Document d) {
        String query = "UPDATE document SET titre=?, auteur=?, categorie=?, enStock=? WHERE id=?";
        try {
            Connection c = SingletonConnection.getInstance();
            PreparedStatement ps = c.prepareStatement(query);

            ps.setString(1, d.getTitre());
            ps.setString(2, d.getAuteur());
            ps.setString(3, d.getCategorie());
            ps.setInt(4, d.getEnStock());
            ps.setInt(5, d.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void delete(Document d) {
        String query = "DELETE FROM document WHERE id=?";
        try {
            Connection c = SingletonConnection.getInstance();
            PreparedStatement ps = c.prepareStatement(query);
            ps.setInt(1, d.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}