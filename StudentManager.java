import java.io.*;
import java.util.*;

public class StudentManager {
    private static final String FILE_PATH = "students.csv";
    private List<Student> students;
    private int nextId;

    public StudentManager() {
        students = new ArrayList<>();
        loadFromFile();
        nextId = students.stream().mapToInt(Student::getId).max().orElse(0) + 1;
    }

    public void addStudent(Scanner scanner) {
        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter age: ");
        int age = InputUtil.readInt(scanner);
        System.out.print("Enter course: ");
        String course = scanner.nextLine().trim();
        System.out.print("Enter marks (out of 100): ");
        double marks = InputUtil.readDouble(scanner);

        Student s = new Student(nextId++, name, age, course, marks);
        students.add(s);
        saveToFile();
        System.out.println("Student added successfully! ID: " + s.getId());
    }

    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.println("\n--- All Students (" + students.size() + ") ---");
        System.out.println("-".repeat(75));
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println("-".repeat(75));
    }

    public void searchStudent(Scanner scanner) {
        System.out.print("Enter student ID to search: ");
        int id = InputUtil.readInt(scanner);
        Student found = findById(id);
        if (found == null) {
            System.out.println("No student found with ID: " + id);
        } else {
            System.out.println("\n" + found);
        }
    }

    public void updateStudent(Scanner scanner) {
        System.out.print("Enter student ID to update: ");
        int id = InputUtil.readInt(scanner);
        Student s = findById(id);

        if (s == null) {
            System.out.println("No student found with ID: " + id);
            return;
        }

        System.out.println("Current record: " + s);
        System.out.println("Enter new values (press Enter to keep current):");

        System.out.print("Name [" + s.getName() + "]: ");
        String name = scanner.nextLine().trim();
        if (!name.isEmpty()) s.setName(name);

        System.out.print("Age [" + s.getAge() + "]: ");
        String ageStr = scanner.nextLine().trim();
        if (!ageStr.isEmpty()) {
            try { s.setAge(Integer.parseInt(ageStr)); } catch (NumberFormatException ignored) {}
        }

        System.out.print("Course [" + s.getCourse() + "]: ");
        String course = scanner.nextLine().trim();
        if (!course.isEmpty()) s.setCourse(course);

        System.out.print("Marks [" + s.getMarks() + "]: ");
        String marksStr = scanner.nextLine().trim();
        if (!marksStr.isEmpty()) {
            try { s.setMarks(Double.parseDouble(marksStr)); } catch (NumberFormatException ignored) {}
        }

        saveToFile();
        System.out.println("Student updated successfully.");
    }

    public void deleteStudent(Scanner scanner) {
        System.out.print("Enter student ID to delete: ");
        int id = InputUtil.readInt(scanner);
        Student s = findById(id);

        if (s == null) {
            System.out.println("No student found with ID: " + id);
            return;
        }

        System.out.print("Confirm delete '" + s.getName() + "'? (yes/no): ");
        String confirm = scanner.nextLine().trim();
        if (confirm.equalsIgnoreCase("yes")) {
            students.remove(s);
            saveToFile();
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    private Student findById(int id) {
        return students.stream().filter(s -> s.getId() == id).findFirst().orElse(null);
    }

    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Student s : students) {
                writer.write(s.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Warning: Could not save data to file. " + e.getMessage());
        }
    }

    private void loadFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    try {
                        students.add(Student.fromCSV(line));
                    } catch (Exception e) {
                        System.out.println("Skipping malformed record: " + line);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Warning: Could not load data from file. " + e.getMessage());
        }
    }
}
