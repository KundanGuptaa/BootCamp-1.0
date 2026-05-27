//Write a prgram to solve the chocolate distribution problem.
package Day6;
import java.util.*;
public class Q6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int a[] = new int[m];
        System.out.print("Array:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        if(m>n){
            System.out.print("-1");;
            return;
        }
        Arrays.sort(a);
        int minDiff=a[m-1]-a[0];
        for(int i=1;i<=n-m;i++){
            int diff=a[i+m-1]-a[i];
            if(diff<minDiff) minDiff=diff;
        }
        System.out.print(minDiff);
    }
}
