package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Article;

public class ArticleDao {

    // 1) Ajouter
    public void insertArticle(Article art) throws SQLException {
        String sql = "INSERT INTO article (code, designation, prixHT, prixTTC, marge, remise, TVA) VALUES (?,?,?,?,?,?,?)";
        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, art.getCode());
            ps.setString(2, art.getDesignation());
            ps.setFloat(3, art.getPrixHT());
            ps.setFloat(4, art.getPrixTTC());
            ps.setFloat(5, art.getMarge());
            ps.setFloat(6, art.getRemise());
            ps.setFloat(7, art.getTVA());
            ps.executeUpdate();
        }
    }

    // 2) Chercher par code
    public Article searchArticle(int code) throws SQLException {
        String sql = "SELECT * FROM article WHERE code = ?";
        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, code);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return map(rs);
                }
            }
        }
        return null;
    }

    // 3) Liste de tous les articles
    public List<Article> getAllArticles() throws SQLException {
        List<Article> list = new ArrayList<>();
        String sql = "SELECT * FROM article";
        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    // 4) Modifier
    public void updateArticle(Article art) throws SQLException {
        String sql = "UPDATE article SET designation=?, prixHT=?, prixTTC=?, marge=?, remise=?, TVA=? WHERE code=?";
        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, art.getDesignation());
            ps.setFloat(2, art.getPrixHT());
            ps.setFloat(3, art.getPrixTTC());
            ps.setFloat(4, art.getMarge());
            ps.setFloat(5, art.getRemise());
            ps.setFloat(6, art.getTVA());
            ps.setInt(7, art.getCode());
            ps.executeUpdate();
        }
    }

    // 5) Supprimer
    public void deleteArticle(int code) throws SQLException {
        String sql = "DELETE FROM article WHERE code = ?";
        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, code);
            ps.executeUpdate();
        }
    }

    // Transforme une ligne de la base en objet Article
    private Article map(ResultSet rs) throws SQLException {
        Article a = new Article();
        a.setCode(rs.getInt("code"));
        a.setDesignation(rs.getString("designation"));
        a.setPrixHT(rs.getFloat("prixHT"));
        a.setPrixTTC(rs.getFloat("prixTTC"));
        a.setMarge(rs.getFloat("marge"));
        a.setRemise(rs.getFloat("remise"));
        a.setTVA(rs.getFloat("TVA"));
        return a;
    }
}
