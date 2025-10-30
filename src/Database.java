import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import models.Concert;
import models.Merchandise;
import models.Track;

import java.sql.*;

public class Database {

    public static ObservableList<Track> getTracks() {
        ObservableList<Track> tracks = FXCollections.observableArrayList();
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM tracks")) {
            while (rs.next()) {
                tracks.add(new Track(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("album")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tracks;
    }

    public static void addTrack(String title, String album) {
        String sql = "INSERT INTO tracks(title, album) VALUES(?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setString(2, album);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void updateTrack(int id, String title, String album) {
        String sql = "UPDATE tracks SET title = ?, album = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setString(2, album);
            pstmt.setInt(3, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteTrack(int id) {
        String sql = "DELETE FROM tracks WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static ObservableList<Concert> getConcerts() {
        ObservableList<Concert> list = FXCollections.observableArrayList();
        String sql = "SELECT * FROM concerts";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Concert(
                        rs.getInt("id"),
                        rs.getString("date"),
                        rs.getString("city"),
                        rs.getString("venue"),
                        rs.getInt("royalty"),
                        rs.getInt("expenses")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void addConcert(String date, String city, String venue, int royalty, int expenses) {
        String sql = "INSERT INTO concerts(date, city, venue, royalty, expenses) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, date);
            pstmt.setString(2, city);
            pstmt.setString(3, venue);
            pstmt.setInt(4, royalty);
            pstmt.setInt(5, expenses);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void updateConcert(int id, String date, String city, String venue, int royalty, int expenses) {
        String sql = "UPDATE concerts SET date=?, city=?, venue=?, royalty=?, expenses=? WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, date);
            pstmt.setString(2, city);
            pstmt.setString(3, venue);
            pstmt.setInt(4, royalty);
            pstmt.setInt(5, expenses);
            pstmt.setInt(6, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteConcert(int id) {
        String sql = "DELETE FROM concerts WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static ObservableList<Merchandise> getMerch() {
        ObservableList<Merchandise> list = FXCollections.observableArrayList();
        String sql = "SELECT * FROM merchandise";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Merchandise(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("type"),
                        rs.getString("size"),
                        rs.getString("color"),
                        rs.getInt("cost_price"),
                        rs.getInt("sell_price"),
                        rs.getInt("current_stock")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void addMerch(String name, String type, String size, String color,
                                int costPrice, int sellPrice, int stock) {
        String sql = "INSERT INTO merchandise(name, type, size, color, cost_price, sell_price, current_stock) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, type);
            pstmt.setString(3, size);
            pstmt.setString(4, color);
            pstmt.setInt(5, costPrice);
            pstmt.setInt(6, sellPrice);
            pstmt.setInt(7, stock);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void updateMerch(int id, String name, String type, String size, String color,
                                   int costPrice, int sellPrice, int stock) {
        String sql = "UPDATE merchandise SET name=?, type=?, size=?, color=?, cost_price=?, sell_price=?, current_stock=? WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, type);
            pstmt.setString(3, size);
            pstmt.setString(4, color);
            pstmt.setInt(5, costPrice);
            pstmt.setInt(6, sellPrice);
            pstmt.setInt(7, stock);
            pstmt.setInt(8, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteMerch(int id) {
        String sql = "DELETE FROM merchandise WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        Connection conn = DriverManager.getConnection( "jdbc:sqlite:band_manager.db" );
        return conn;
    }

    public static void init() throws SQLException {
        String[] createTables = {
                "CREATE TABLE IF NOT EXISTS tracks (\n" +
                "    id INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                "    title TEXT NOT NULL,\n" +
                "    album TEXT\n" +
                ");",
                "CREATE TABLE IF NOT EXISTS concerts (\n" +
                "    id INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                "    date TEXT NOT NULL,\n" +
                "    city TEXT NOT NULL,\n" +
                "    venue TEXT NOT NULL,\n" +
                "    royalty INTEGER,\n" +
                "    expenses INTEGER\n" +
                ");",
                "CREATE TABLE IF NOT EXISTS merchandise (\n" +
                "    id INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                "    name TEXT NOT NULL,\n" +
                "    type TEXT NOT NULL,\n" +
                "    size TEXT,\n" +
                "    color TEXT,\n" +
                "    cost_price INTEGER,\n" +
                "    sell_price INTEGER,\n" +
                "    current_stock INTEGER DEFAULT 0\n" +
                ");"
        };
        try ( Connection conn = DriverManager.getConnection( "jdbc:sqlite:band_manager.db" );
            Statement stmt = conn.createStatement()) {
            for ( String sql : createTables ) {
                stmt.execute( sql );
            }
            System.out.println( "Таблицы созданы" );
        } catch (SQLException e) {
            System.err.println("Ошибка при создании таблиц: " + e.getMessage());
        }
    }
}
