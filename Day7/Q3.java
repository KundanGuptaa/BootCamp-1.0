//Write a program to check if a number is power of two.
package Day7;
import java.util.*;
public class Q3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        boolean pow=false;
        if(n<=0){
            pow=false;
            return;
        }
        pow=(n&(n-1))==0;

        if(pow){
            System.out.print(n+" is power of 2.");
        }else{
            System.out.println(n+" is not power of 2");
        }
    }
}
