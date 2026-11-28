package Day3.Arrays.Vowels;

import java.util.Scanner;

public class Vowels {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String word = scanner.nextLine();

        int numberOfVowels = 0;

        for(int i = 0; i<word.length(); i++){
            if(word.charAt(i) == 'a' || word.charAt(i) =='e' || word.charAt(i) =='i' || word.charAt(i) =='o'|| word.charAt(i) =='u'){
                numberOfVowels++;
            }
        }
        System.out.println(numberOfVowels);
    }
}
