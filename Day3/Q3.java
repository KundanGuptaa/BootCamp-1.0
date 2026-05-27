import java.util.*;
public class Q3 {
    public static void fab(int n){
        int a=0;int b = 1;int c=0;
        int t=n;
        System.out.print("Fibonacci:");
        for(int {
            c=a+b;
            a=b;
            b=c;
            n--;
            if((t-3)==n){
                break;
            }
        }
        System.out.print(c);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter num:");
        int n=sc.nextInt();
        fab(n);
    }
}
