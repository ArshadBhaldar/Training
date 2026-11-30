
package Day3.Simple_menu_using_switch;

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


