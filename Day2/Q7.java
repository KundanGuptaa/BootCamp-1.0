import java.util.*;
public class Q7 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 1 for CM and 2 for kg to g");
        int choice=sc.nextInt();
        double val=sc.nextDouble();
        if(choice == 1){
            System.out.println(val/100.0);
        }else if(choice==2){
            System.out.println(val*1000.0);
        }
    }
}
