import java.util.*;
public class Q2 {
    public static void fab(int n){
        int a=0;int b = 1;int c=0;
        System.out.println("Fibonacci Series:");
        System.out.print(a+","+b);
        while(n>0){
            c=a+b;
            a=b;
            b=c;
            n--;
            System.out.print(","+c);
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter num:");
        int n=sc.nextInt();
        fab(n);
    }
}
