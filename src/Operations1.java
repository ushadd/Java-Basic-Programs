import java.util.Scanner;

class ArthimeticOperations
{
    public int sum(int a,int b)
    {
        return a+b;
    }
    public int sub(int a,int b)
    {
        return a-b;
    }
    public int mul(int a,int b)
    {
        return a*b;
    }
    public float div(int a,int b)
    {
        return a/b;
    }
}

public class Operations1 {
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        ArthimeticOperations  obj = new ArthimeticOperations();
        System.out.println();
        System.out.println("Enter a value");
        int a = input.nextInt();
        System.out.println("Enter b value");
        int b = input.nextInt();
        int i=obj.sum(a,b);
        System.out.println("Addition : "+i);
        int j=obj.sub(a,b);
        System.out.println("subtraction :"+j);
        int k=obj.mul(a,b);
        System.out.println("Multiplication :"+k);
        float l=obj.div(a,b);
        System.out.println("Division :"+l);

    }
}
