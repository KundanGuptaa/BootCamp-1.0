//Write a program to count the numebr of bits to be flipped to convert A to B.
package Day7;
import java.util.*;
public class Q7 {
    public static  int countSetBits(int x){
        int count =0;
        while(x>0){
            if((x&1)!=0){
                count++;
                x=x>>1;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int A=sc.nextInt();
        int B=sc.nextInt();
        int X=A^B;
        System.out.println(countSetBits(X));
    }
}
