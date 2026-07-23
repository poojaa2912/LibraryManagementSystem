import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("     LIBRARY MANAGEMENT SYSTEM");
            System.out.println("=================================");

            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Add Student");
            System.out.println("5. View Students");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("8. View Issued Books");
            System.out.println("9. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    // Add Book
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    BookDAO.addBook(
                            title,
                            author,
                            quantity
                    );

                    break;


                case 2:

                    // View Books
                    BookDAO.viewBooks();

                    break;


                case 3:

                    // Search Book
                    System.out.print(
                            "Enter book title to search: "
                    );

                    String searchTitle =
                            sc.nextLine();

                    BookDAO.searchBook(
                            searchTitle
                    );

                    break;


                case 4:

                    // Add Student
                    System.out.print(
                            "Enter Student Name: "
                    );

                    String name =
                            sc.nextLine();

                    System.out.print(
                            "Enter Student Email: "
                    );

                    String email =
                            sc.nextLine();

                    StudentDAO.addStudent(
                            name,
                            email
                    );

                    break;


                case 5:

                    // View Students
                    StudentDAO.viewStudents();

                    break;


                case 6:

                    // Issue Book
                    System.out.print(
                            "Enter Book ID: "
                    );

                    int issueBookId =
                            sc.nextInt();

                    System.out.print(
                            "Enter Student ID: "
                    );

                    int issueStudentId =
                            sc.nextInt();

                    IssueDAO.issueBook(
                            issueBookId,
                            issueStudentId
                    );

                    break;


                case 7:

                    // Return Book
                    System.out.print(
                            "Enter Book ID: "
                    );

                    int returnBookId =
                            sc.nextInt();

                    System.out.print(
                            "Enter Student ID: "
                    );

                    int returnStudentId =
                            sc.nextInt();

                    IssueDAO.returnBook(
                            returnBookId,
                            returnStudentId
                    );

                    break;


                case 8:

                    // View Issued Books
                    IssueDAO.viewIssuedBooks();

                    break;


                case 9:

                    // Exit
                    System.out.println(
                            "\nThank you for using "
                            + "Library Management System!"
                    );

                    break;


                default:

                    System.out.println(
                            "Invalid choice! "
                            + "Please try again."
                    );
            }

        } while (choice != 9);

        sc.close();
    }
}