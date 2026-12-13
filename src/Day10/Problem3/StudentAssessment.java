
package Day10.Problem3;

import java.util.Scanner;

public class StudentAssessment {

    static final int SUBJECT_COUNT = 5;
    static final int STUDENT_COUNT = 10;

    static final String[] subjects = {
            "Java",
            "Database",
            "Web Technology",
            "Computer Networks",
            "Software Testing"
    };

    // Calculate total marks
    static int calculateTotal(int[] marks) {
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return total;
    }

    // Calculate average marks
    static double calculateAverage(int[] marks) {
        return (double) calculateTotal(marks) / SUBJECT_COUNT;
    }

    // Check whether student has passed
    static boolean checkPass(int[] marks) {

        for (int mark : marks) {
            if (mark < 35) {
                return false;
            }
        }

        return true;
    }

    // Calculate grade
    static String calculateGrade(int[] marks) {

        if (!checkPass(marks)) {
            return "F";
        }

        double average = calculateAverage(marks);

        if (average >= 85) {
            return "A";
        } else if (average >= 70) {
            return "B";
        } else if (average >= 55) {
            return "C";
        } else {
            return "D";
        }
    }

    // Find highest and lowest marks
    static void findHighestLowest(int[] marks) {

        int highest = marks[0];
        int lowest = marks[0];

        int highestIndex = 0;
        int lowestIndex = 0;

        for (int i = 1; i < SUBJECT_COUNT; i++) {

            if (marks[i] > highest) {
                highest = marks[i];
                highestIndex = i;
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
                lowestIndex = i;
            }
        }

        System.out.println("Highest Subject: " +
                subjects[highestIndex] + " (" + highest + ")");

        System.out.println("Lowest Subject: " +
                subjects[lowestIndex] + " (" + lowest + ")");
    }

    // Read and validate marks
    static int readMark(Scanner sc, String subject) {

        int mark;

        while (true) {

            System.out.print(subject + " Marks: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid integer.");
                sc.next();
                continue;
            }

            mark = sc.nextInt();

            if (mark >= 0 && mark <= 100) {
                return mark;
            }

            System.out.println("Marks must be between 0 and 100.");
        }
    }

    // Display student result
    static void displayResult(String name, int[] marks) {

        int total = calculateTotal(marks);
        double average = calculateAverage(marks);
        String grade = calculateGrade(marks);

        System.out.println("\n===== STUDENT RESULT =====");

        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.printf("Average: %.2f%n", average);

        System.out.println("Status: " +
                (checkPass(marks) ? "PASS" : "FAIL"));

        System.out.println("Grade: " + grade);

        findHighestLowest(marks);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double classTotal = 0;

        for (int i = 0; i < STUDENT_COUNT; i++) {

            System.out.println("\nEnter details for Student " + (i + 1));

            System.out.print("Student Name: ");
            String name = sc.nextLine();

            int[] marks = new int[SUBJECT_COUNT];

            for (int j = 0; j < SUBJECT_COUNT; j++) {
                marks[j] = readMark(sc, subjects[j]);
            }

            displayResult(name, marks);

            classTotal += calculateTotal(marks);

            sc.nextLine(); // Consume newline before next student's name
        }

        double classAverage =
                classTotal / (STUDENT_COUNT * SUBJECT_COUNT);

        System.out.println("\n===== CLASS RESULT =====");

        System.out.printf("Class Average: %.2f%n", classAverage);

        sc.close();
    }
}
