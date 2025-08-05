import java.sql.*;
import java.util.Scanner;

public class LibraryManager {
    static final String DB_URL = "jdbc:mysql://localhost:3306/library";
    static final String USER = "root";      // MySQL username
    static final String PASS = "root";      // MySQL password

    static Connection conn;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            conn = DriverManager.getConnection(DB_URL, USER, PASS);

            while (true) {
                
                System.out.println("\n====== LIBRARY MENU ======");
                System.out.println("1. Add Record");
                System.out.println("2. View All Records");
                System.out.println("3. Update Record");
                System.out.println("4. Delete Record");
                System.out.println("5. Exit");
                System.out.print("Choose: ");
                int choice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (choice) {
                    case 1: 
                    addRecord(); 
                    break;
                    case 2: 
                    viewRecords();
                    break;
                    case 3:
                    updateRecord();
                     break;
                    case 4: 
                    deleteRecord(); 
                    break;
                    case 5:
                        conn.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void addRecord() throws SQLException {
        System.out.print("Book Title: ");
        String title = scanner.nextLine();
        System.out.print("Author: ");
        String author = scanner.nextLine();
        System.out.print("Genre: ");
        String genre = scanner.nextLine();
        System.out.print("Publisher: ");
        String publisher = scanner.nextLine();

        System.out.print("Member Name: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Issue Date (YYYY-MM-DD): ");
        String issueDate = scanner.nextLine();

        String sql = "INSERT INTO library_data (book_title, author, genre, publisher, member_name, email, phone, issue_date, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, 'issued')";

        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, title);
        pstmt.setString(2, author);
        pstmt.setString(3, genre);
        pstmt.setString(4, publisher);
        pstmt.setString(5, name);
        pstmt.setString(6, email);
        pstmt.setString(7, phone);
        pstmt.setString(8, issueDate);

        int rows = pstmt.executeUpdate();
        System.out.println(rows + " record(s) added.");
    }

    static void viewRecords() throws SQLException {
        String sql = "SELECT * FROM library_data";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        System.out.println("\n---- All Library Records ----");
        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Book: " + rs.getString("book_title") + " by " + rs.getString("author"));
            System.out.println("Genre: " + rs.getString("genre"));
            System.out.println("Publisher: " + rs.getString("publisher"));
            System.out.println("Member: " + rs.getString("member_name")); 
            System.out.println("Email: " + rs.getString("email")); 
            System.out.println ("Phone: " + rs.getString("phone"));
            System.out.println("Issued On: " + rs.getString("issue_date"));
            System.out.println("-------------------------------");
        }
    }

    static void updateRecord() throws SQLException {
        System.out.print("Enter ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("New Return Date (YYYY-MM-DD): ");
        String returnDate = scanner.nextLine();

        String sql = "UPDATE library_data SET return_date = ?, status = 'returned' WHERE id = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, returnDate);
        pstmt.setInt(2, id);

        int rows = pstmt.executeUpdate();
        System.out.println(rows + " record(s) updated.");
    }

    static void deleteRecord() throws SQLException {
        System.out.print("Enter ID to delete: ");
        int id = scanner.nextInt();

        String sql = "DELETE FROM library_data WHERE id = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, id);

        int rows = pstmt.executeUpdate();
        System.out.println(rows + " record(s) deleted.");
    }
}
