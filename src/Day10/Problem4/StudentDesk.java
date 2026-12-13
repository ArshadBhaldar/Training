package Day10.Problem4;

import java.util.Scanner;

public class StudentDesk {

    private static final int MAX_STUDENTS = 20;
    private static String[] studentNames = new String[MAX_STUDENTS];
    private static String[] courseNames = new String[MAX_STUDENTS];
    private static int count = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        do {
            displayMenu();
            System.out.print("Enter your choice: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume leftover newline
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear invalid input
                continue;
            }

            switch (choice) {
                case 1:
                    addStudent(scanner);
                    break;
                case 2:
                    listStudents();
                    break;
                case 3:
                    searchStudent(scanner);
                    break;
                case 4:
                    System.out.println("Total enrolled students: " + count + "/" + MAX_STUDENTS);
                    break;
                case 5:
                    updateCourse(scanner);
                    break;
                case 6:
                    deleteStudent(scanner);
                    break;
                case 7:
                    System.out.println("Exiting Student Desk. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select between 1 and 7.");
            }
            System.out.println();

        } while (choice != 7);

        scanner.close();
    }

    // 1. Menu Display Method
    private static void displayMenu() {
        System.out.println("=== Mini Academy Student Desk ===");
        System.out.println("1. Add Student");
        System.out.println("2. List Students");
        System.out.println("3. Search by Name");
        System.out.println("4. Count Students");
        System.out.println("5. Update Course (Extension)");
        System.out.println("6. Delete Student (Extension)");
        System.out.println("7. Exit");
    }

    // 2. Add Student Method
    private static void addStudent(Scanner scanner) {
        if (count >= MAX_STUDENTS) {
            System.out.println("Error: The student list is full (Max " + MAX_STUDENTS + " students).");
            return;
        }

        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Error: Student name cannot be blank.");
            return;
        }

        if (findStudentIndex(name) != -1) {
            System.out.println("Error: A student with the name '" + name + "' already exists.");
            return;
        }

        System.out.print("Enter course name: ");
        String course = scanner.nextLine().trim();

        if (course.isEmpty()) {
            System.out.println("Error: Course name cannot be blank.");
            return;
        }

        studentNames[count] = name;
        courseNames[count] = course;
        count++;
        System.out.println("Student '" + name + "' added successfully.");
    }

    // 3. List Students Method
    private static void listStudents() {
        if (count == 0) {
            System.out.println("The student list is currently empty.");
            return;
        }

        System.out.printf("%-6s %-25s %-25s%n", "S.No", "Student Name", "Course");
        System.out.println("--------------------------------------------------------");
        for (int i = 0; i < count; i++) {
            System.out.printf("%-6d %-25s %-25s%n", (i + 1), studentNames[i], courseNames[i]);
        }
    }

    // 4. Search Student Method
    private static void searchStudent(Scanner scanner) {
        if (count == 0) {
            System.out.println("The student list is empty. Nothing to search.");
            return;
        }

        System.out.print("Enter student name to search: ");
        String query = scanner.nextLine().trim();

        int index = findStudentIndex(query);
        if (index != -1) {
            System.out.println("Match Found -> Name: " + studentNames[index] + " | Course: " + courseNames[index]);
        } else {
            System.out.println("No student found matching '" + query + "'.");
        }
    }

    // Extension: Update a Student's Course
    private static void updateCourse(Scanner scanner) {
        if (count == 0) {
            System.out.println("The student list is empty.");
            return;
        }

        System.out.print("Enter student name to update course: ");
        String name = scanner.nextLine().trim();

        int index = findStudentIndex(name);
        if (index == -1) {
            System.out.println("Student '" + name + "' not found.");
            return;
        }

        System.out.print("Enter new course name for " + studentNames[index] + ": ");
        String newCourse = scanner.nextLine().trim();

        if (newCourse.isEmpty()) {
            System.out.println("Error: Course name cannot be blank.");
            return;
        }

        courseNames[index] = newCourse;
        System.out.println("Course updated successfully for " + studentNames[index] + ".");
    }

    // Extension: Delete a Student and Shift Array Values Left
    private static void deleteStudent(Scanner scanner) {
        if (count == 0) {
            System.out.println("The student list is empty.");
            return;
        }

        System.out.print("Enter student name to delete: ");
        String name = scanner.nextLine().trim();

        int index = findStudentIndex(name);
        if (index == -1) {
            System.out.println("Student '" + name + "' not found.");
            return;
        }

        String removedName = studentNames[index];

        // Shift elements left to fill the gap
        for (int i = index; i < count - 1; i++) {
            studentNames[i] = studentNames[i + 1];
            courseNames[i] = courseNames[i + 1];
        }

        // Clear the trailing duplicate reference and decrement count
        studentNames[count - 1] = null;
        courseNames[count - 1] = null;
        count--;

        System.out.println("Student '" + removedName + "' has been deleted.");
    }

    // Helper Method: Case-Insensitive Lookup
    private static int findStudentIndex(String name) {
        for (int i = 0; i < count; i++) {
            if (studentNames[i].equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }
}