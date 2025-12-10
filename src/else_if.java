import java.util.Scanner;

public class else_if {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter an Integer");
         int num = input.nextInt();
         if(num>0){
             System.out.println("Number is positive");
         }
         else if(num<0){
             System.out.println("Number is Negative");
         }
         else{
             System.out.println("Number is zero");
         }

    }
}
