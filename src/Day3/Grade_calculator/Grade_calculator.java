package Day3.Arrays.Grade_calculator;

import java.util.Scanner;

public class Grade_calculator {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int marks = scanner.nextInt();

        if(marks > 80){
            System.out.println("Grade A");

        }else if(marks > 60) {
            System.out.println("Grade B");

        } else if (marks > 40) {
            System.out.println("Grade C");

        }

    }
}
