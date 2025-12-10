import java.util.Scanner;

public class RelationalOperators {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a and b number: ");
        int a =sc.nextInt();
        int b =sc.nextInt();
        System.out.println(a==b);
        System.out.println(a!=b);
        System.out.println(a>b);
        System.out.println(a<b);
        System.out.println(a>=b);
        System.out.println(a<=b);

    }
}
