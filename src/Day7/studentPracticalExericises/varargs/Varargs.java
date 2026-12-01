package Day7.studentPracticalExericises.varargs;

public class Varargs {
    static void add(int ...numbers){
        int sum = 0;
        for(int num: numbers){
            sum = sum + num;
        }

        System.out.println("Sum: " + sum);
    }

    public static void main(String[] args){
        add(10, 20);
    }
}
