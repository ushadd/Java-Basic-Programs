import java.util.Scanner;

public class If_else {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age: ");
        int age = sc.nextInt();
        if(age>18)
        {
            System.out.println("Eligible to vote");
        }
        else {
            System.out.println("Better try next year");
        }
    }
}
