//Write a program to print boundry elemnts of  matrix
package Day9;
import java.util.*;
public class Q2 {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.print("Row:");
       int r=sc.nextInt();
       System.out.print("Col:");
       int c=sc.nextInt();
       int a[][]=new int[r][c];
       for(int i=0;i<r;i++){
        for(int j=0;j<c;j++){
            a[i][j]=sc.nextInt();
        }}
       for(int i=0;i<r;i++){
        for(int j=0;j<c;j++){
            if(i==0||i==r-1||j==0||j==c-1) System.out.print(a[i][j]+" ");
            else System.out.print("  ");
        }
        System.out.println();
       }
    }
}
