//Write a program if there is pair with sum x in a sorted array;
package Day8;
import java.util.*;
public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Sum:");
        int x = sc.nextInt();
        System.out.print("Array Length:");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter Array:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int l=0,r=n-1;
        while(l<r){
            if(a[l]+a[r]==x){
                System.out.println("("+a[l]+","+a[r]+")");
                l++;r--;
            }else if(a[l]+a[r]<x){
                l++;
            }else{
                r--;
            }
        }
    }
}
