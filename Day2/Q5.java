import java.util.*;
public class Q4 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 1st side of triangle:");
        float s1=sc.nextFloat();
        System.out.print("Enter 2nd side of triangle:");
        float s2=sc.nextFloat();
        System.out.print("Enter 3rd side of triangle:");
        float s3=sc.nextFloat();
        if((s1+s2+s3)==180){
            System.out.println("Valid triangle.");
        }
        else{
            System.out.println("Not a valid traingle.");
        }
    }
}
