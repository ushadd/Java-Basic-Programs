import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number");
        int num= input.nextInt();
        int n=num;
        int r=0;
        while(num!=0)
        {
            int a=num%10;
            r=r+a*a*a;
            num=num/10;
        }
        if(r==n)
        {
            System.out.println("Armstrong number");
        } else {
            System.out.println("Not an Armstrong number");
        }
    }
}
