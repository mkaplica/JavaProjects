package application.logic.database;

import application.logic.Decision;

import java.io.File;
import java.sql.*;

public class Database {
    public static void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS decisions (\n"
                + " id INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                + " date TEXT NOT NULL,\n"
                + " component TEXT NOT NULL,\n"
                + " person TEXT NOT NULL,\n"
                + " importance TEXT NOT NULL,\n"
                + " description TEXT\n"
                + ");";

        try (Connection conn = ConnectDatabase.connect()) {
            assert conn != null;
            try (Statement stmt = conn.createStatement()) {
                stmt.execute(sql);
                System.out.println("Tabela decisions została utworzona.");
            }
        } catch (SQLException e) {
            System.out.println("Błąd podczas tworzenia tabeli: " + e.getMessage());
        }
    }
    public static void insertDecision(Decision decision) {
        String sql = "INSERT INTO decisions(date, component, person, importance, description) VALUES(?, ?, ?, ?, ?)";

        try (Connection conn = ConnectDatabase.connect()) {
            assert conn != null;
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, decision.getDate().toString());
                pstmt.setString(2, decision.getComponent());
                pstmt.setString(3, decision.getPerson().toString());
                pstmt.setInt(4, decision.getImportance());
                pstmt.setString(5, decision.getDescription());

                pstmt.executeUpdate();
                System.out.println("Dodano decyzję do bazy danych.");
            }
        } catch (SQLException e) {
            System.out.println("Błąd podczas wstawiania decyzji: " + e.getMessage());
        }
    }
    public static void removeDatabase(String fileName){
        try (Connection conn = ConnectDatabase.connect()){
            assert conn != null;
            conn.close();
            File file = new File(fileName);
            if (file.delete()) {
                System.out.println("Baza danych " + fileName + " została usunięta.");
            } else {
                System.out.println("Nie udało się usunąć bazy danych.");
            }
        }catch (SQLException e){
            System.out.println("Błąd połączenia z bazą danych" + e.getMessage());
        }
    }
    public static void printDatabase(){
        String sql = "SELECT * FROM decisions";
        try (Connection conn = ConnectDatabase.connect()) {
            assert conn != null;
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {
                print(rs);
            }
        } catch (SQLException e) {
            System.out.println("Błąd podczas wypisywania tabeli: " + e.getMessage());
        }
    }
    public static void searchForInDatabase(String category, String element){
        String sql = "SELECT * FROM decisions WHERE " + category + " = ?";
        try (Connection conn = ConnectDatabase.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, element);
            ResultSet rs = pstmt.executeQuery();
            print(rs);

        } catch (SQLException e) {
            System.out.println("Błąd zapytania do bazy danych: " + e.getMessage());
        }
    }
    private static void print(ResultSet rs) throws SQLException {
        try {
            if(rs.next()) {
                System.out.println("[id][date][component][person][importance][description]");

                do {
                    System.out.println("[" + rs.getInt("id") + "] " +
                            "[" + rs.getString("date") + "] " +
                            "[" + rs.getString("component") + "] " +
                            "[" + rs.getString("person") + "] " +
                            "[" + rs.getString("importance") + "] " +
                            "[" + rs.getString("description") + "] ");
                } while (rs.next());

                System.out.println("Tabela decisions została wypisana.");
            }
            else
                System.out.println("Brak danych do wyświetlenia.");
        }catch(SQLException e){
            System.out.println("Błąd zapytania do bazy danych: " + e.getMessage());
        }
    }
}