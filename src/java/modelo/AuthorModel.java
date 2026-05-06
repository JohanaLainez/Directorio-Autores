package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AuthorModel {

    public boolean authorExists(String authorName, String birthDate) {
        boolean exists = false;

        try {
            Connection con = Conexion.getConexion();
            String sql = "SELECT COUNT(*) FROM author WHERE author_name = ? AND birth_date = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, authorName);
            ps.setString(2, birthDate);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                exists = rs.getInt(1) > 0;
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error validating duplicate author: " + e.getMessage());
        }

        return exists;
    }

    public void insertAuthor(Author author) {
        try {
            Connection con = Conexion.getConexion();
            String sql = "INSERT INTO author(author_name, birth_date, phone, id_genre) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, author.getAuthorName());
            ps.setString(2, author.getBirthDate());
            ps.setString(3, author.getPhone());
            ps.setInt(4, author.getIdGenre());

            ps.executeUpdate();

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error inserting author: " + e.getMessage());
        }
    }

    public List<Author> listAuthors() {
        List<Author> list = new ArrayList<>();

        try {
            Connection con = Conexion.getConexion();
            String sql = "SELECT a.id_author, a.author_name, a.birth_date, a.phone, a.id_genre, "
                    + "g.genre_name "
                    + "FROM author a "
                    + "INNER JOIN literarygenre g ON a.id_genre = g.id_genre "
                    + "ORDER BY a.id_author";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Author author = new Author();
                author.setIdAuthor(rs.getInt("id_author"));
                author.setAuthorName(rs.getString("author_name"));
                author.setBirthDate(rs.getString("birth_date"));
                author.setPhone(rs.getString("phone"));
                author.setIdGenre(rs.getInt("id_genre"));
                author.setGenreName(rs.getString("genre_name"));
                list.add(author);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error listing authors: " + e.getMessage());
        }

        return list;
    }

    public List<Author> listAuthorsByGenre(int idGenre) {
        List<Author> list = new ArrayList<>();

        try {
            Connection con = Conexion.getConexion();
            String sql = "SELECT a.id_author, a.author_name, a.birth_date, a.phone, a.id_genre, "
                    + "g.genre_name "
                    + "FROM author a "
                    + "INNER JOIN literarygenre g ON a.id_genre = g.id_genre "
                    + "WHERE a.id_genre = ? "
                    + "ORDER BY a.id_author";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idGenre);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Author author = new Author();
                author.setIdAuthor(rs.getInt("id_author"));
                author.setAuthorName(rs.getString("author_name"));
                author.setBirthDate(rs.getString("birth_date"));
                author.setPhone(rs.getString("phone"));
                author.setIdGenre(rs.getInt("id_genre"));
                author.setGenreName(rs.getString("genre_name"));
                list.add(author);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error filtering authors by genre: " + e.getMessage());
        }

        return list;
    }

    public void updateAuthor(Author author) {
        try {
            Connection con = Conexion.getConexion();
            String sql = "UPDATE author SET author_name = ?, birth_date = ?, phone = ?, id_genre = ? "
                    + "WHERE id_author = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, author.getAuthorName());
            ps.setString(2, author.getBirthDate());
            ps.setString(3, author.getPhone());
            ps.setInt(4, author.getIdGenre());
            ps.setInt(5, author.getIdAuthor());

            ps.executeUpdate();

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error updating author: " + e.getMessage());
        }
    }

    public void deleteAuthor(int idAuthor) {
        try {
            Connection con = Conexion.getConexion();
            String sql = "DELETE FROM author WHERE id_author = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idAuthor);

            ps.executeUpdate();

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error deleting author: " + e.getMessage());
        }
    }
}