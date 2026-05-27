import java.util.*;

public class Q1 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your number to check:");
        int n=sc.nextInt();
        if(n>0){
            System.out.println("Number is positive.");
        }
        else if(n<0)
            {
                System.out.println("Number is negative.");
            }
        else{
            System.out.println("Number is Zero");
        }
    }
}
