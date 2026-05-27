import java.util.*;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Array Size:");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.print("Sum:");
        int sum = sc.nextInt();
        System.out.print("Array Element:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int start = 0;
        int curSum = 0;
        for (int end = 0; end < n; end++) {
            curSum += a[end];
            while (curSum > sum && start <= end) {
                curSum -= a[start];
                start++;
            }
            if (curSum == sum) {
                System.out.printf("Subarray found from " + start + " to " + end);
                return;
                
            }
        }
        System.out.printf("Not found.");
        return;

    }
}
