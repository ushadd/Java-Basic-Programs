import java.util.Scanner;

public class SwappingTemp {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter first number");
        int a=scan.nextInt();
        System.out.println("Enter second number");
        // Swapping two numbers Using temp variable
        int b=scan.nextInt();
        int temp;
        temp=a;
        a=b;
        b=temp;
        System.out.println("After Swapping a=" +a+",b="+b);
    }
}
