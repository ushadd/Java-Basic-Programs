import java.util.Scanner;

public class If_else3 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value: ");
        int num = sc.nextInt();
        if(num%2==0)
        {
            System.out.println("You are even");
        }
        else {
            System.out.println("You are odd");
        }

    }
}
