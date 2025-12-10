import java.util.Scanner;

public class LeftAnglePattern {
        public static void main(String[] args) {
            Scanner sc= new Scanner(System.in);
            System.out.print("Enter the num of rows ");
            int n= sc.nextInt();
            //Left angle triangle
            for (int i = 1; i <= n; i++) {
                for (int j = n; j >= i; j--) {
                    System.out.print(" ");
                }
                for(int k=1; k<=i; k++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }

}

