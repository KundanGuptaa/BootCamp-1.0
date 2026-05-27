import java.util.*;
public class Q4 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your albhabet:");
        char alpha=sc.next().charAt(0);
        if(alpha=='a'||alpha=='e'||alpha=='i'||alpha=='o'||alpha=='u'||alpha=='A'||alpha=='E'||alpha=='I'||alpha=='O'||alpha=='U'){
            System.out.println("Charecter is Vowel.");
        }
        else{
            System.out.println("Charecter is not Vowel.");
        }
    }
}
