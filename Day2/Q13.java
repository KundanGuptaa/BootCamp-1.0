// Write a program to calculate the GCD and LCM of two numbers
import java.util.*;
public class Q13 {
    public static void main(String args[]){
        int a,b;
        Scanner sc=new Scanner(System.in);
        a=sc.nextInt();
        b=sc.nextInt();
        int x=a,y=b;
        while(y!=0){
            int r=x%y;
            x=y;
            y=r;
        }
        int gcd = x;
        int lcm = (a/gcd)*b;
        System.out.print("GCD="+gcd+"\nLCM="+lcm);

    }
}
