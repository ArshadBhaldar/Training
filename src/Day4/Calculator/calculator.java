package Day4.Calculator;

public class calculator {
    private int num1;
    private int num2;

    public void setNum1(int num1){
        this.num1 = num1;
    }

    public void setNum2(int num2){
        this.num2 = num2;
    }

    public int addition(){
        return this.num1+this.num2;
    }

    public int subtraction(){
        return this.num1-this.num2;
    }

    public int multiplication(){
        return this.num1*this.num2;
    }

    public double division(){
        if(num2 == 0){
            throw new ArithmeticException("Cannot divide by zero");
        }
        return (double)num1/num2;
    }
}
