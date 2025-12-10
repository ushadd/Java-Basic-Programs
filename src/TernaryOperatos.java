import java.util.Scanner;

public class TernaryOperatos {
    static void main() {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a=sc.nextInt();
        System.out.print("Enter b number: ");
        int b=sc.nextInt();
        int r = (a>b)?a:b;
        System.out.println(r);
    }
}
