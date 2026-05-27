import java.util.*;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Size of array:");
        int n = sc.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter value of " + i+1 + " element:");
            a[i] = sc.nextInt();
        }
        int l=0,r=n-1;
        while(l<r){
            int temp=a[l];
            a[l]=a[r];
            a[r]=temp;
            l++;
            r--;
        }
        System.out.print("Enter Reversed  array:");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i]);
        }
    }
}
