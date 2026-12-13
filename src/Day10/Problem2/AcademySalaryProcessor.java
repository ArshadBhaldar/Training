
package Day10.Problem2;

import java.util.Scanner;

class Trainer {
    String name;
    double baseSalary;
    int workingDays;
    int presentDays;
    int paidLeaveDays;

    Trainer(String name, double baseSalary, int workingDays,
            int presentDays, int paidLeaveDays) {
        this.name = name;
        this.baseSalary = baseSalary;
        this.workingDays = workingDays;
        this.presentDays = presentDays;
        this.paidLeaveDays = paidLeaveDays;
    }

    int payableDays() {
        return presentDays + paidLeaveDays;
    }

    double dailyRate() {
        return baseSalary / workingDays;
    }

    double attendancePercentage() {
        return (double) presentDays / workingDays * 100;
    }

    double grossPayable() {
        return dailyRate() * payableDays();
    }

    double penalty() {
        if (payableDays() < workingDays * 0.75) {
            return baseSalary * 0.02;
        }
        return 0;
    }

    double finalPayable() {
        return Math.max(0, grossPayable() - penalty());
    }

    void displayDetails() {
        System.out.println("\n----- Trainer Salary Details -----");
        System.out.println("Trainer Name: " + name);
        System.out.printf("Daily Rate: ₹%.2f%n", dailyRate());
        System.out.println("Payable Days: " + payableDays());
        System.out.printf("Attendance: %.2f%%%n",
                attendancePercentage());
        System.out.printf("Gross Payable: ₹%.2f%n", grossPayable());
        System.out.printf("Penalty: ₹%.2f%n", penalty());
        System.out.printf("Final Payable: ₹%.2f%n", finalPayable());
    }
}

public class AcademySalaryProcessor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Trainer[] trainers = new Trainer[3];
        double totalPayout = 0;

        for (int i = 0; i < 3; i++) {

            System.out.println("\nEnter details for Trainer " + (i + 1));

            System.out.print("Enter trainer name: ");
            String name = sc.nextLine();

            double salary;
            do {
                System.out.print("Enter base salary: ");
                salary = sc.nextDouble();

                if (salary <= 0) {
                    System.out.println("Salary must be greater than zero.");
                }
            } while (salary <= 0);

            int workingDays;
            do {
                System.out.print("Enter working days (1-31): ");
                workingDays = sc.nextInt();

                if (workingDays < 1 || workingDays > 31) {
                    System.out.println("Working days must be between 1 and 31.");
                }
            } while (workingDays < 1 || workingDays > 31);

            int presentDays;
            do {
                System.out.print("Enter present days: ");
                presentDays = sc.nextInt();

                if (presentDays < 0 || presentDays > workingDays) {
                    System.out.println("Invalid present days.");
                }
            } while (presentDays < 0 || presentDays > workingDays);

            int paidLeaveDays;
            do {
                System.out.print("Enter approved paid leave days: ");
                paidLeaveDays = sc.nextInt();

                if (paidLeaveDays < 0 ||
                        paidLeaveDays > workingDays - presentDays) {
                    System.out.println("Invalid paid leave days.");
                }
            } while (paidLeaveDays < 0 ||
                    paidLeaveDays > workingDays - presentDays);

            sc.nextLine(); // Consume newline

            trainers[i] = new Trainer(
                    name, salary, workingDays,
                    presentDays, paidLeaveDays
            );

            trainers[i].displayDetails();

            totalPayout += trainers[i].finalPayable();
        }

        System.out.println("\n===== ACADEMY MONTHLY PAYOUT =====");

        for (Trainer trainer : trainers) {
            System.out.printf("%s : ₹%.2f%n",
                    trainer.name, trainer.finalPayable());
        }

        System.out.printf("Total Payout: ₹%.2f%n", totalPayout);

        sc.close();
    }
}
