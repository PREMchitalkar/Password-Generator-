import java.sql.*;
import java.util.Scanner;

public class VisitorManagement {
    static final String DB_URL = "jdbc:mysql://localhost:3306/visitor_db";
    static final String USER = "root";
    static final String PASS = "new_password";

    static Connection conn;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, USER, PASS);
            System.out.println("✅ Connected to Visitor DB");

            while (true) {
                System.out.println("\n1. New Visitor Entry\n2. Show All Visitors\n3. Exit");
                System.out.print("Choose option: ");
                int ch = sc.nextInt();

                switch (ch) {
                    case 1 -> addVisitor();
                    case 2 -> showVisitors();
                    case 3 -> {
                        System.out.println("Exiting...");
                        conn.close();
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void addVisitor() {
        try {
            sc.nextLine(); // consume newline
            System.out.print("Visitor Name: ");
            String name = sc.nextLine();
            System.out.print("Contact: ");
            String contact = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Host Name (Whom to Meet): ");
            String host = sc.nextLine();
            System.out.print("Purpose: ");
            String purpose = sc.nextLine();

            String sql = "INSERT INTO visitors (name, contact, email, host_name, purpose) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, contact);
            ps.setString(3, email);
            ps.setString(4, host);
            ps.setString(5, purpose);
            ps.executeUpdate();
            System.out.println("✅ Visitor entry saved.");
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    static void showVisitors() {
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM visitors ORDER BY entry_time DESC");

            System.out.println("\n--- Visitor Logs ---");
            while (rs.next()) {
                System.out.printf("ID: %d | Name: %s | Host: %s | Purpose: %s | Time: %s\n",
                    rs.getInt("id"), rs.getString("name"), rs.getString("host_name"),
                    rs.getString("purpose"), rs.getTimestamp("entry_time").toString());
            }

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}