
package Day2.Arrays.Simple_menu_using_switch;

import java.util.Scanner;

public class Simple_menu_using_switch {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first number: ");
        int first_num = scanner.nextInt();

        System.out.println("Enter operation (+, -, *, /): ");
        String operation = scanner.next();

        System.out.println("Enter second number: ");
        int second_num = scanner.nextInt();

        switch (operation) {

            case "+":
                System.out.println("Result: " + (first_num + second_num));
                break;

            case "-":
                System.out.println("Result: " + (first_num - second_num));
                break;

            case "*":
                System.out.println("Result: " + (first_num * second_num));
                break;

            case "/":
                if (second_num != 0) {
                    System.out.println("Result: " + (double) first_num / second_num);
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            default:
                System.out.println("Invalid operation");
        }

        scanner.close();
    }
}


package Simple_menu_using_switch;

import java.util.Scanner;

public class Simple_menu_using_switch {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("----- CALCULATOR MENU -----");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Division");
        System.out.println("4. Multiplication");

        System.out.print("Enter your choice (1-4): ");
        int choice = scanner.nextInt();

        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();

        switch (choice) {

            case 1:
                System.out.println("Result: " + (num1 + num2));
                break;

            case 2:
                System.out.println("Result: " + (num1 - num2));
                break;

            case 3:
                if (num2 != 0) {
                    System.out.println("Result: " + (num1 / num2));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            case 4:
                System.out.println("Result: " + (num1 * num2));
                break;

            default:
                System.out.println("Invalid choice!");
        }

        scanner.close();
    }
}
