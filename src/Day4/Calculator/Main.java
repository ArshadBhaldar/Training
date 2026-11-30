package Day4.Calculator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();

        calculator calculator = new calculator();
        calculator.setNum1(num1);
        calculator.setNum2(num2);

        System.out.println(calculator.addition());
        System.out.println(calculator.subtraction());
        System.out.println(calculator.multiplication());
        System.out.println(calculator.division());
    }


}
