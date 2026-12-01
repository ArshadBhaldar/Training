package Day6.Exception_handling;

public class exceptionHandling {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("cannot divide by zero");
        }finally {
            System.out.println("program continues");
        }
    }
}
