package Day6.Multiple_catch_block;

import java.security.spec.ECField;

public class multipleCatchBlock {
    public static void main(String [] args){
        try{
            int [] values = {10, 20};
            System.out.println(values[3]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid array position");
        }catch(Exception e){
            System.out.println("some other problem occured");
        }
    }
}
