import java.util.*;
public class Add {
     public static void main(String k[]){
        Scanner ob = new Scanner(System.in);
        int a = ob.nextInt();
        int r,s=0;
        while (a>0){
            r=a%10;
            a=a/10;
            s=s*10+r;
        }
    System.out.println(s);
     }
}
