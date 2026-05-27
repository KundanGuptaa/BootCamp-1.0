import java.util.*;
public class Q11 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your number:");
        int num=sc.nextInt();
        int num1=num;
        int rev=0;
        while(num1>0){
            rev=rev*10+(num1%10);
            num1/=10;
        }
        if(num==rev){
            System.out.println("Number is Palindrome");
        }else{
            System.out.println("Number is not Palindrome");
        }
    }
}
