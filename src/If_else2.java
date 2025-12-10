import java.util.Scanner;

public class If_else2 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value: ");
        int a = sc.nextInt();
        System.out.print("Enter b value: ");
        int b = sc.nextInt();
        if(a>b)
        {
          System.out.println(a);
        }
        else {
            System.out.println(b);
        }
    }
}
