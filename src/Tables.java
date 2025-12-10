import java.util.Scanner;

public class Tables
{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the number to print its table");
        int n = scan.nextInt();
        System.out.println("Multiplication Table of "+n);
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + "*" + i + "=" + (n * i));
        }
    }
}
