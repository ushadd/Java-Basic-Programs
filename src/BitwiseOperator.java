import java.util.Scanner;

public class BitwiseOperator {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a and b number: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(a&b);
        System.out.println(a|b);
        System.out.println(a^b);
        System.out.println(~a);
        System.out.println(a<<2);
        System.out.println(a>>2);
    }
}
