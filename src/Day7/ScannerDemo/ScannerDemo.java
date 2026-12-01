package Day7.ScannerDemo;

import java.util.Scanner;

public class ScannerDemo {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("Enter age: ");
        int age = sc.nextInt();

        System.out.println("Enter percentage: ");
        double percentage = sc.nextDouble();

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Percentage" + percentage);

    }
}
