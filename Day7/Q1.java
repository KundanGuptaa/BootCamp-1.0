package Day7;
import java.util.*;
public class Q1 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        if((n&(1<<k)) != 0){
            System.out.print("Set");
        }else{
            System.out.print("Not Set");;
        }
    }
}
