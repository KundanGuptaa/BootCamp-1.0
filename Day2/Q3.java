import java.util.Scanner;
public class Q3 {
    public static void main(String args[]){
        int year;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Year to check:");
        year=sc.nextInt();
        if((year%4==0&&year%100!=0)||year%400==0){
            System.out.println("Year is leap.");
        }else{
            System.out.println("Year is not leap.");
        }
    }
    
}
