package Day3.Arrays;

public class Arrays {
    public static void main(String[] args) {
//        int[] arr = {10, 20, 30, 40, 50};
//
//        System.out.println(arr[0]);
//        System.out.println(arr[1]);
//        System.out.println(arr[2]);
//
//        arr[4] = 55;
//
//        for(int i = 0; i<arr.length; i++){
//            System.out.println(arr[i]);
//        }

        int [] numbers = {15, 19, 29, 10, 28};

        int sum = 0;
        for(int i = 0; i < numbers.length; i++){
            sum = sum + numbers[i];
        }
        System.out.println(sum);


        int average = sum / numbers.length;

        System.out.println(average);


        int minimum = numbers[0];
        for(int i = 0; i < numbers.length; i++){
            if(numbers[i] < minimum){
                minimum = numbers[i];
            }
        }
        System.out.println(minimum);

        int maximum = 0;
        for(int i = 0; i < numbers.length; i++){
            if(numbers[i] > maximum){
                maximum = numbers[i];
            }
        }
        System.out.println(maximum);



        }
}
