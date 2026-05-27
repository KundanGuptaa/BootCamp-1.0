import java.util.*;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter SIze of array:");
        int l = sc.nextInt();
        int arr[] = new int[l];
        for (int i = 0; i < l; i++) {
            System.out.print("Enter value of "+i+" element:");
            arr[i] = sc.nextInt();
        }
        int first = arr[0];
        int second=0;
        boolean foundSecond = false;
        for (int i = 1; i < l; i++) {
            if (arr[i] > first)
                first = arr[i];
        }

        for (int i = 0; i < l; i++) {
            if (arr[i] != first) {
                if (!foundSecond) {
                    second = arr[i];
                    foundSecond = true;
                }else if(arr[i]>second){
                    second=arr[i];
                }
            }
        }
        if(!foundSecond)
            System.out.println("No Second largest element found.");
        else
            System.out.println("Second Largest Distinct="+second);
    }

}
