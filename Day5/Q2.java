import java.util.*;
public class Q2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter array Size:");
        int n=sc.nextInt();
        System.out.print("Window:");
        int k=sc.nextInt();
        int a[]=new int[n];
        System.out.print("Array:");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0;i<k;i++){
            sum+=a[i];
        }
        int maxSum=sum;
        for(int i=k;i<n;i++){
            sum+=a[i]-a[i-k];
            maxSum=Math.max(maxSum,sum);
        }
        System.out.println("Maximum Sum: "+maxSum);
    }
    
}
