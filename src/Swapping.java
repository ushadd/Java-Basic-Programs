import java.util.Scanner;

public class Swapping {
    public static void main(String[] args)
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter first number");
        int a=sc.nextInt();
        System.out.println("Enter second number");
        int b=sc.nextInt();
        // Swapping two numbers without using temp variable
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After Swapping a=" +a+",b="+b);

    }
}
