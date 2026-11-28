package Day3.Arrays.Search_an_element;

import java.util.Scanner;

public class Search_an_element {
    public static void main(String [] args){

        Scanner scanner = new Scanner(System.in);
        int value = scanner.nextInt();

        int [] arr = {12, 53, 4, 66, 23};

        boolean found = false;

        for( int i = 0; i < arr.length; i++){
            if(arr[i] == value){
                System.out.println("Found at index " + i);
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("Not found");
        }

        scanner.close();
    }
}
