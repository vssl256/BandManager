package controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import models.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Database {

    public static void insertMerchSale(MerchSale sale) {
        String sql = "INSERT INTO merch_sales (concert_id, merchandise_id, quantity, date) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, sale.getConcertId());
            pstmt.setInt(2, sale.getMerchandiseId());
            pstmt.setInt(3, sale.getQuantity());
            pstmt.setString(4, sale.getDate());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void updateMerchSale(MerchSale sale) {
        String sql = "UPDATE merch_sales SET quantity = ?, date = ? WHERE concert_id = ? AND merchandise_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, sale.getQuantity());
            pstmt.setString(2, sale.getDate());
            pstmt.setInt(3, sale.getConcertId());
            pstmt.setInt(4, sale.getMerchandiseId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteMerchSale(int concertId, int merchandiseId) {
        String sql = "DELETE FROM merch_sales WHERE concert_id = ? AND merchandise_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, concertId);
            pstmt.setInt(2, merchandiseId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<MerchSale> getMerchSales() {
        List<MerchSale> list = new ArrayList<>();
        String sql = "SELECT \n" +
                "            ms.concert_id,\n" +
                "            ms.merchandise_id,\n" +
                "            ms.quantity,\n" +
                "            ms.date,\n" +
                "            c.venue AS concert_name,\n" +
                "            m.name AS merchandise_name\n" +
                "        FROM merch_sales ms\n" +
                "        JOIN concerts c ON ms.concert_id = c.id\n" +
                "        JOIN merchandise m ON ms.merchandise_id = m.id";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                MerchSale sale = new MerchSale(
                        rs.getInt("concert_id"),
                        rs.getInt("merchandise_id"),
                        rs.getInt("quantity"),
                        rs.getString("date"),
                        rs.getString("concert_name"),
                        rs.getString("merchandise_name")
                );
                list.add(sale);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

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

    public static class SetlistsDAO {
        private final Connection conn;

        public SetlistsDAO(Connection conn) {
            this.conn = conn;
        }

        public ObservableList<Setlist> getAll() {
            ObservableList<Setlist> list = FXCollections.observableArrayList();
            String sql = "SELECT s.concert_id, c.city || ' - ' || c.venue AS concert_name, " +
                    "s.track_id, t.title AS track_name, s.order_number " +
                    "FROM setlists s " +
                    "JOIN concerts c ON s.concert_id = c.id " +
                    "JOIN tracks t ON s.track_id = t.id " +
                    "ORDER BY c.date, s.order_number";
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Setlist(
                            rs.getInt("concert_id"),
                            rs.getString("concert_name"),
                            rs.getInt("track_id"),
                            rs.getString("track_name"),
                            rs.getInt("order_number")
                    ));
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return list;
        }

        public void add(Setlist s) {
            String sql = "INSERT INTO setlists (concert_id, track_id, order_number) VALUES (?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, s.getConcertId());
                ps.setInt(2, s.getTrackId());
                ps.setInt(3, s.getOrderNumber());
                ps.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        public void update(Setlist s) {
            String sql = "UPDATE setlists SET order_number = ? WHERE concert_id = ? AND track_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, s.getOrderNumber());
                ps.setInt(2, s.getConcertId());
                ps.setInt(3, s.getTrackId());
                ps.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        public void delete(Setlist s) {
            String sql = "DELETE FROM setlists WHERE concert_id = ? AND track_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, s.getConcertId());
                ps.setInt(2, s.getTrackId());
                ps.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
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
                ");",
                "CREATE TABLE IF NOT EXISTS setlists (\n" +
                "   concert_id INTEGER NOT NULL,\n" +
                "   track_id INTEGER NOT NULL,\n" +
                "   order_number INTEGER NOT NULL,\n" +
                "   PRIMARY KEY (concert_id, track_id),\n" +
                "   FOREIGN KEY (concert_id) REFERENCES concerts(id) ON DELETE CASCADE,\n" +
                "   FOREIGN KEY (track_id) REFERENCES tracks(id) ON DELETE CASCADE\n" +
                ");",
                "CREATE TABLE IF NOT EXISTS merch_sales (\n" +
                "   concert_id INTEGER NOT NULL,\n" +
                "   merchandise_id INTEGER NOT NULL,\n" +
                "   quantity INTEGER NOT NULL DEFAULT 0,\n" +
                "   date TEXT,\n" +
                "   FOREIGN KEY (concert_id) REFERENCES concerts(id) ON DELETE CASCADE,\n" +
                "   FOREIGN KEY (merchandise_id) REFERENCES merchandise(id) ON DELETE CASCADE\n" +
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
