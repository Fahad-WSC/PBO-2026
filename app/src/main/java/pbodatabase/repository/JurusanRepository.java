package pbodatabase.repository;
import java.sql.*;
import java.util.ArrayList;
import pbodatabase.AppConfig;

public class JurusanRepository {
    
    public ArrayList<Jurusan> getAll() {
        ArrayList<Jurusan> listJurusan = new ArrayList<>();
        String url = "jdbc:postgresql://" + AppConfig.HOST + ":" + AppConfig.PORT + "/" + AppConfig.DATABASE;
        String query = "SELECT * FROM jurusan";

        try (Connection conn = DriverManager.getConnection(url, AppConfig.USER, AppConfig.PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String nama = rs.getString("nama_jurusan");
                
                Jurusan jurusan = new Jurusan(id, nama);
                listJurusan.add(jurusan);
            }
        } catch (SQLException e) {
            System.out.println("Error database: " + e.getMessage());
        }
        return listJurusan;
    }

    public void add(String namaJurusan) {
        String url = "jdbc:postgresql://" + AppConfig.HOST + ":" + AppConfig.PORT + "/" + AppConfig.DATABASE;
        String query = "INSERT INTO jurusan (nama_jurusan) VALUES (?)";

        try (Connection conn = DriverManager.getConnection(url, AppConfig.USER, AppConfig.PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, namaJurusan);
            pstmt.executeUpdate();
            System.out.println("Jurusan berhasil ditambahkan!");
        } catch (SQLException e) {
            System.out.println("Error database: " + e.getMessage());
        }
    }

    private static class Jurusan {
        private int id;
        private String namaJurusan;

        public Jurusan(int id, String namaJurusan) {
            this.id = id;
            this.namaJurusan = namaJurusan;
        }

        public int getId() {
            return id;
        }

        public String getNamaJurusan() {
            return namaJurusan;
        }
    }
}