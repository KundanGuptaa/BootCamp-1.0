//Write a program to find the union and intersection of sorted arrays.
package Day6;
import java.util.*;
public class Q2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();
        int a[]=new int[m];
        int b[]=new int[n];
        for(int i=0;i<n;i++){
            
        }
        int i=0,j=0;
        System.out.print("Union:");
        while(i<n&&j<m){
            if(i>0&&a[i]==a[i-1]){
                i++;
                continue;
            }if(j>0&&b[j]==b[j-1]){
                j++;
                continue;
            }
            if(a[i]<b[j]){
                System.out.print("")
            }
        }
        System.out.print("\nIntersection:");
        i=0;
    }
}
