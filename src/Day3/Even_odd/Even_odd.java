// wap to print even and odd numbers form 1 to 1000
package Day3.Arrays.Even_odd;

public class Even_odd {
    public static void main(String[] args){
        for(int i = 1; i <= 1000; i++){
            if(i % 2 == 0){
                System.out.println(i + ": even");
            }else{
                System.out.println(i + ": odd");
            }
        }
    }
}
