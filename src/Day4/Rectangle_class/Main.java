package Day4.Rectangle_class;

public class Main {
    public static void main(String[] args){
        rectangleClass rectangle_1 = new rectangleClass(4,8);
        rectangleClass rectangle_2 = new rectangleClass(2, 8);

        System.out.println(rectangle_1.getLength());
        System.out.println(rectangle_1.getBreadth());
        System.out.println(rectangle_1.area());

        System.out.println(rectangle_2.area());
    }
}
