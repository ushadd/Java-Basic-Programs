import java.util.Scanner;

public class AssignmentOperators {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value");
        int a = sc.nextInt();
        System.out.println("Enter b value");
        int b = sc.nextInt();
        System.out.println(a=b);
        System.out.println(a+=b);
        System.out.println(a-=b);
        System.out.println(a*=b);
        System.out.println(a/=b);
        System.out.println(a%=b);
        System.out.println(a>>=b);
        System.out.println(a<<=b);
        System.out.println(a&=b);
        System.out.println(a^=b);
    }
}
