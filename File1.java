
import java.util.*;
public class File1 {
    public static void main(string [] args){
        Scanner ob = new Scanner (System.in);
        // int n = ob.nextInt();
        for (int n = -128; n<=127; n++){
         System.out.print("the binary value of "+n+" is :");
        for (int i = 8; i>0; i--){

        if((n&(1<<(i-1)))>0){
            System.out.print(1);
        }
        else{
            System.out.print(0);
        }
        System.out.println();
        }
    }
} 


}