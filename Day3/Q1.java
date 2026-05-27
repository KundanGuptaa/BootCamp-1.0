import java.util.*;
public class Q1 {
    public static int fact(int n){
        if(n==1){
            return 1;
        }
        return n*fact(n-1);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your number to find factorial:");
        int n=sc.nextInt();
        System.out.print("Factorial="+fact(n));
    }
}
