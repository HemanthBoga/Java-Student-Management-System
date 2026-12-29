import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student Course");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number from 1 to 5.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Email: ");
                    String email = scanner.nextLine().trim();
                    System.out.print("Course: ");
                    String course = scanner.nextLine().trim();
                    System.out.print("Age: ");
                    try {
                        int age = Integer.parseInt(scanner.nextLine().trim());
                        boolean added = dao.addStudent(new Student(name, email, course, age));
                        System.out.println(added ? "Student added successfully." : "Failed to add student.");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid age.");
                    }
                    break;
                case 2:
                    List<Student> students = dao.getAllStudents();
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        students.forEach(System.out::println);
                    }
                    break;
                case 3:
                    System.out.print("Student ID to update: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("New Course: ");
                        String newCourse = scanner.nextLine().trim();
                        boolean updated = dao.updateStudentCourse(id, newCourse);
                        System.out.println(updated ? "Student updated successfully." : "Student ID not found.");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID.");
                    }
                    break;
                case 4:
                    System.out.print("Student ID to delete: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        boolean deleted = dao.deleteStudent(id);
                        System.out.println(deleted ? "Student deleted successfully." : "Student ID not found.");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID.");
                    }
                    break;
                case 5:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
