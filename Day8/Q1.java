package Day8;
import java.util.*;
public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n; i++){
            a[i] = sc.nextInt();
        }
        int[] prod = new int[n];
        for(int i = 0; i < n; i++){
            prod[i] = 1;
            for(int j = 0; j < n; j++){
                if(i != j){
                    prod[i] = prod[i] * a[j];
                }
            }
        }
        for(int i = 0; i < n; i++){
            System.out.print(prod[i] + " ");
        }
    }
}
