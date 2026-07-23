import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BookDAO {

    // Add a new book
    public static void addBook(String title, String author, int quantity) {

        String sql = "INSERT INTO books (title, author, quantity) VALUES (?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setInt(3, quantity);

            ps.executeUpdate();

            System.out.println("Book added successfully!");

            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Error adding book!");

            e.printStackTrace();
        }
    }


    // View all books
    public static void viewBooks() {

        String sql = "SELECT * FROM books";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== ALL BOOKS =====");

            while (rs.next()) {

                System.out.println(
                    "ID: " + rs.getInt("id")
                    + " | Title: " + rs.getString("title")
                    + " | Author: " + rs.getString("author")
                    + " | Quantity: " + rs.getInt("quantity")
                );
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Error viewing books!");

            e.printStackTrace();
        }
    }


    // Search book
    public static void searchBook(String title) {

        String sql = "SELECT * FROM books WHERE title LIKE ?";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "%" + title + "%");

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            System.out.println("\n===== SEARCH RESULTS =====");

            while (rs.next()) {

                found = true;

                System.out.println(
                    "ID: " + rs.getInt("id")
                    + " | Title: " + rs.getString("title")
                    + " | Author: " + rs.getString("author")
                    + " | Quantity: " + rs.getInt("quantity")
                );
            }

            if (!found) {
                System.out.println("No book found!");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Error searching book!");

            e.printStackTrace();
        }
    }
}