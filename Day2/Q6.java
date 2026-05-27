import java.util.*;

public class Q6 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter you character.");
        char alpha = sc.next().charAt(0);
        switch (alpha) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u': {
                System.out.println("Character is vowel.");
                break;
            }
            default: {
                System.out.println("Character is not vowel.");
                break;
            }
        }
    }
}
