import java.util.Scanner;

public class LogicalOperators {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a and b number: ");
        int a =sc.nextInt();
        int b =sc.nextInt();
        System.out.println(a>b && a==0);
        System.out.println(a<=2 || b>a);
        System.out.println(!(a<=2 || b>a));

    }

    public static class methods {
        public static void main(String[] args) {}

    }
}
