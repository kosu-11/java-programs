import java.util.Scanner;
public class fib {
    public static void main(String[] args){
        Scanner ob = new Scanner(System.in);
        int n = ob.nextInt();
        int a=0 ,b=1;
        for(int i =0; i<n;i++){
            int s= a+b;
        
        System.out.println(a);
        a=b;
        b=s;

}     
}
}
