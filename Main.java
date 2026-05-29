import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("===================================");
        System.out.println("   Student Management System");
        System.out.println("===================================");

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = InputUtil.readInt(scanner);

            switch (choice) {
                case 1 -> manager.addStudent(scanner);
                case 2 -> manager.viewAllStudents();
                case 3 -> manager.searchStudent(scanner);
                case 4 -> manager.updateStudent(scanner);
                case 5 -> manager.deleteStudent(scanner);
                case 0 -> System.out.println("Exiting... Goodbye!");
                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);

        scanner.close();
    }
}
