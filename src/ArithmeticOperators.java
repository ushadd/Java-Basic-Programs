import java.util.Scanner;

public class ArithmeticOperators {
    static void main() {

        Scanner sc = new Scanner(System.in); //User accepting values
        System.out.print("Enter a and b number: ");
        int a =sc.nextInt();
        int b =sc.nextInt();

        System.out.println("Addition " + (a+b)); //addition
        System.out.println("Sub " +(a-b)); //subtraction
        System.out.println("Muti " +(a*b)); // Multiplication
        System.out.println("Div " +(a/b)); // Division
        System.out.println("Mod " +(a%b)); // Modulas division
        System.out.println("Incre " +(b++)); // increment
        System.out.println("Decre " +(--a));
    }
}
