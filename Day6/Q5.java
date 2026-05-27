//Write a program to find common elements in 3 sorted arrays.
package Day6;

import java.util.*;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int a[] = new int[m];
        System.out.print("Array 1:");
        for (int i = 0; i < m; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Array 2:");
        int n = sc.nextInt();
        int b[] = new int[n];
        for (int i = 0; i < n; i++) {
            b[i] = sc.nextInt();
        }
        System.out.print("Array 3:");
        int o = sc.nextInt();
        int c[] = new int[o];
        for (int i = 0; i < o; i++) {
            c[i] = sc.nextInt();
        }
        int i=0,j=0,k=0;
        while(i<n&&j<m&&k<o){
            if(a[i]==b[j]&&b[j]==c[k]){
                System.out.print(a[i]);
                i++;
                j++;
                k++;
            }else if(a[i]<b[j]){
                j++;
            }else{
                k++;
            }
        }

    }
}
