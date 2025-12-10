import java.util.Scanner;

public class Nested_if {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number");
        int a= input.nextInt();
        System.out.println("Enter b number");
        int b= input.nextInt();
        System.out.println("Enter c number");
        int c= input.nextInt();
        if(a>b){
            if(a>c){
                System.out.println("The largest number is "+a);
            }
            else{
                System.out.println("The largest number is "+c);
            }
        }
        else {
            if(b>c){
                System.out.println("The largest number is "+b);
            }
            else{
                System.out.println("The largest number is "+c);
            }

        }
    }
}
