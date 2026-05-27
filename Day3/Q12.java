import java.util.*;
public class Q12 {
    public static int gcd(int a,int b){
        if(b==0) return a;
        return gcd(b,a%b);
    }
    public static void main(String args[]){
        int a,b;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 1st Value:");
        a=sc.nextInt();
        System.out.print("Enter 2nd Value:");
        b=sc.nextInt();
        System.out.println("GCD="+gcd(a,b));
    }
}
