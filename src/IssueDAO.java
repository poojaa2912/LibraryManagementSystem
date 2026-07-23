import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class IssueDAO {

    // ==============================
    // 1. ISSUE A BOOK
    // ==============================
    public static void issueBook(int bookId, int studentId) {

        String checkBook =
                "SELECT quantity FROM books WHERE id = ?";

        String checkStudent =
                "SELECT id FROM students WHERE id = ?";

        String issueBook =
                "INSERT INTO issued_books " +
                "(book_id, student_id, issue_date, status) " +
                "VALUES (?, ?, CURDATE(), 'Issued')";

        String updateQuantity =
                "UPDATE books SET quantity = quantity - 1 WHERE id = ?";

        try {

            Connection con = DBConnection.getConnection();

            // Check if book exists
            PreparedStatement bookPs =
                    con.prepareStatement(checkBook);

            bookPs.setInt(1, bookId);

            ResultSet bookRs =
                    bookPs.executeQuery();

            if (!bookRs.next()) {

                System.out.println("Book not found!");

                bookRs.close();
                bookPs.close();
                con.close();

                return;
            }

            // Check book quantity
            int quantity =
                    bookRs.getInt("quantity");

            if (quantity <= 0) {

                System.out.println(
                        "Book is currently unavailable!"
                );

                bookRs.close();
                bookPs.close();
                con.close();

                return;
            }

            bookRs.close();
            bookPs.close();


            // Check if student exists
            PreparedStatement studentPs =
                    con.prepareStatement(checkStudent);

            studentPs.setInt(1, studentId);

            ResultSet studentRs =
                    studentPs.executeQuery();

            if (!studentRs.next()) {

                System.out.println(
                        "Student not found!"
                );

                studentRs.close();
                studentPs.close();
                con.close();

                return;
            }

            studentRs.close();
            studentPs.close();


            // Issue the book
            PreparedStatement issuePs =
                    con.prepareStatement(issueBook);

            issuePs.setInt(1, bookId);
            issuePs.setInt(2, studentId);

            issuePs.executeUpdate();

            issuePs.close();


            // Reduce book quantity
            PreparedStatement updatePs =
                    con.prepareStatement(updateQuantity);

            updatePs.setInt(1, bookId);

            updatePs.executeUpdate();

            updatePs.close();

            con.close();

            System.out.println(
                    "Book issued successfully!"
            );

        } catch (Exception e) {

            System.out.println(
                    "Error issuing book!"
            );

            e.printStackTrace();
        }
    }


    // ==============================
    // 2. RETURN A BOOK
    // ==============================
    public static void returnBook(
            int bookId,
            int studentId) {

        String findIssue =
                "SELECT id FROM issued_books " +
                "WHERE book_id = ? " +
                "AND student_id = ? " +
                "AND status = 'Issued' " +
                "LIMIT 1";

        String returnBook =
                "UPDATE issued_books " +
                "SET status = 'Returned', " +
                "return_date = CURDATE() " +
                "WHERE id = ?";

        String increaseQuantity =
                "UPDATE books " +
                "SET quantity = quantity + 1 " +
                "WHERE id = ?";

        try {

            Connection con =
                    DBConnection.getConnection();


            // Find active issue record
            PreparedStatement findPs =
                    con.prepareStatement(findIssue);

            findPs.setInt(1, bookId);
            findPs.setInt(2, studentId);

            ResultSet rs =
                    findPs.executeQuery();

            if (!rs.next()) {

                System.out.println(
                        "No active issue record found!"
                );

                rs.close();
                findPs.close();
                con.close();

                return;
            }

            int issueId =
                    rs.getInt("id");

            rs.close();
            findPs.close();


            // Update issue status
            PreparedStatement returnPs =
                    con.prepareStatement(returnBook);

            returnPs.setInt(1, issueId);

            returnPs.executeUpdate();

            returnPs.close();


            // Increase book quantity
            PreparedStatement quantityPs =
                    con.prepareStatement(
                            increaseQuantity
                    );

            quantityPs.setInt(1, bookId);

            quantityPs.executeUpdate();

            quantityPs.close();

            con.close();

            System.out.println(
                    "Book returned successfully!"
            );

        } catch (Exception e) {

            System.out.println(
                    "Error returning book!"
            );

            e.printStackTrace();
        }
    }


    // ==============================
    // 3. VIEW ALL ISSUED BOOKS
    // ==============================
    public static void viewIssuedBooks() {

        String sql =
                "SELECT ib.id, b.title, s.name, " +
                "ib.issue_date, ib.return_date, ib.status " +
                "FROM issued_books ib " +
                "JOIN books b ON ib.book_id = b.id " +
                "JOIN students s ON ib.student_id = s.id";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            System.out.println(
                    "\n===== ISSUED BOOKS ====="
            );

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                        "Issue ID: "
                        + rs.getInt("id")
                        + " | Book: "
                        + rs.getString("title")
                        + " | Student: "
                        + rs.getString("name")
                        + " | Issue Date: "
                        + rs.getDate("issue_date")
                        + " | Return Date: "
                        + rs.getDate("return_date")
                        + " | Status: "
                        + rs.getString("status")
                );
            }

            if (!found) {

                System.out.println(
                        "No issue records found!"
                );
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println(
                    "Error viewing issued books!"
            );

            e.printStackTrace();
        }
    }
}