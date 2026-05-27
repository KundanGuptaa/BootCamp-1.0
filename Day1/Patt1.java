import java.util.*;
public class Patt1 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        // for(int i=1;i<=5;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
        // for(int i=5;i>=1;i--){
        //     for(int j=1;j<=i;j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
        // for(int i=1;i<=5;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print(j);
        //     }
        //     System.out.println();
        // }
        // for(int i=1;i<=5;i++){
        //     char ch= 'A';
        //     for(int j=1;j<=i;j++){
        //         System.out.print(ch);
        //         ch++;
        //     }
        //     System.out.println();
        // }
        // for(int i=1;i<=5;i++){
        //     for(int j=4;j>=i;j--){
        //         System.out.print(" ");
        //     }
        //     for(int k=1;k<=i;k++){
        //         System.out.print("*");;
        //     }
        //     for(int k=2;k<=i;k++){
        //         System.out.print("*");;
        //     }

        //     System.out.println();
        // }
        // for(int i=1;i<=5;i++){
        //     for(int j=4;j>=i;j--){
        //         System.out.print(" ");
        //     }
        //     for(int k=1;k<=i;k++){
        //         System.out.print(k);;
        //     }
        //     for(int k=i-1;k>=1;k--){
        //         System.out.print(k);
        //     }

        //     System.out.println();
        // }
        // for(int i=1;i<=5;i++){
        //     char ch='A';
        //     for(int j=4;j>=i;j--){
        //         System.out.print(" ");
        //     }
        //     for(int k=1;k<=i;k++){
        //         System.out.print(ch);;
        //         ch++;
        //     }
        //     char ch1=ch-=2;
        //     for(int k=i-1;k>=1;k--){
        //         System.out.print(ch1);
        //         ch1--;
        //     }

        //     System.out.println();
        // }
        // for(int i=5;i>=1;i--){
        //     for(int j=5;j>=i;j--){
        //         System.out.print(" ");
        //     }
        //     for(int k=1;k<=i;k++){
        //         System.out.print(k);;
        //     }
        //     for(int k=1;k<=i-1;k++){
        //         System.out.print(i-k);;
        //     }

        //     System.out.println();
        // }
        // int n=10;
        // for(int i=1;i<=n;i++){
        //     for(int s=1;s<=n-i;s++)
        //         System.out.print(" ");
        //     for(int j=1;j<=2*i-1;j++){
        //         if(i==n||j==1||j==2*i-1)
        //             System.out.print("*");
        //         else
        //             System.out.print(" ");
        //     }
        //     System.out.println();
        // }
        // int n=sc.nextInt();
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=i;j++)
        //         System.out.print("* ");
        //     for(int j=1;j<=2*(n-i);j++)
        //         System.out.print("  ");
        //     for(int j=1;j<=i;j++)
        //         System.out.print("* ");
        //     System.out.println();
        // }
        // for(int i=n-1;i>=1;i--){
        //     for(int j=1;j<=i;j++)
        //         System.out.print("* ");
        //     for(int j=1;j<=2*(n-i);j++)
        //         System.out.print("  ");
        //     for(int j=1;j<=i;j++)
        //         System.out.print("* ");
        //     System.out.println();
        // }
        int n=sc.nextInt();
        int a[][]=new int[50][50];
        int num=1;
        for(int col=1;col<=n;col++){
            for(int row =col;row<=n;row++){
                a[row][col]=num;
                num++;
            }
        }
        for(int row=1;row<=n;row++){
            for(int col=1;col<=row;col++){
                System.out.print(a[row][col]);
            }
            System.out.println();
        }

    }
}
