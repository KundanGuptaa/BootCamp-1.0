//Write a program if there is pair with sum x in a sorted array;
package Day8;

import java.util.*;

public class Q4 {
    public static int findTripletSum(int a[], int n, int x) {
        for (int i = 0; i < n - 2; i++) {
            int l = i + 1;
            int r = n - 1;
            while (l < r) {
                int sum = a[i] + a[l] + a[r];
                if (sum == x) {
                    System.out.println("Triplet found:" + a[i] + "," + a[l] + "," + a[r]);
                    return 1;
                } else if (sum < x) {
                    l++;
                } else {
                    r--;
                }
            }
        }
        System.out.println("No triplet found.");
        return 0;
    }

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
        findTripletSum(a, n, x);
    }
}
