import java.util.Scanner;

public class DowhileEvenOdd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("user input");
        int n=input.nextInt();
        //the output will printed based on the user input, if the user enters the even numbers then it prints the series of even or vice versa
        do{
            System.out.println(n);
            n+=2;
        }while(n<100);
    }
}
