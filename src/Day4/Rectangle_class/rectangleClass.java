package Day4.Rectangle_class;

public class rectangleClass {
    private int length;
    private int breadth;

    rectangleClass(int length, int breadth){
        this.length = length;
        this.breadth = breadth;
    }

    public int getLength(){
        return this.length;
    }

    public int getBreadth(){
        return this.breadth;
    }

    public int area(){
        return this.length*this.breadth;
    }
}
