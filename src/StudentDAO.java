import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    // Add a new student
    public static void addStudent(String name, String email) {

        String sql = "INSERT INTO students (name, email) VALUES (?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, email);

            ps.executeUpdate();

            System.out.println("Student added successfully!");

            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Error adding student!");

            e.printStackTrace();
        }
    }


    // View all students
    public static void viewStudents() {

        String sql = "SELECT * FROM students";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== ALL STUDENTS =====");

            while (rs.next()) {

                System.out.println(
                    "ID: " + rs.getInt("id")
                    + " | Name: " + rs.getString("name")
                    + " | Email: " + rs.getString("email")
                );
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Error viewing students!");

            e.printStackTrace();
        }
    }
}