package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class LiteraryGenreModel {

    public List<LiteraryGenre> listGenres() {
        List<LiteraryGenre> list = new ArrayList<LiteraryGenre>();

        try {
            Connection con = Conexion.getConexion();
            String sql = "SELECT id_genre, genre_name FROM literarygenre ORDER BY genre_name";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                LiteraryGenre genre = new LiteraryGenre();
                genre.setIdGenre(rs.getInt("id_genre"));
                genre.setGenreName(rs.getString("genre_name"));
                list.add(genre);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error listing genres: " + e.getMessage());
        }

        return list;
    }
}