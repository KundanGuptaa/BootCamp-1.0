//Write a program to find the odd occuring numbers.
package Day7;

import java.util.*;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int res=0;
        for(int i=0;i<n;i++){
            res=res^a[i];
        }
        System.out.print("Num:"+res);
    }
}
