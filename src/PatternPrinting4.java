import java.util.Scanner;
public class PatternPrinting4 {
        public static void main(String[] args) {
            Scanner sc= new Scanner(System.in);
            System.out.print("Enter the num of rows ");
            int n= sc.nextInt();
            //hollow nested loop for Right angle triangle
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= i; j++) {
                    if (i == n || j == 1 || i == j) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }
}
