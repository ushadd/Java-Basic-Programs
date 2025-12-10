import java.util.Scanner;

class person
{
    public void details(String name, int age)
    {
        System.out.println(name+" "+age);
    }
}

public class UserMethod {
    public static void main()
    {
        person obj = new person();
        Scanner sc = new  Scanner(System.in);
        System.out.println("Enter the details of your person");
        String name=sc.nextLine();
        int age = sc.nextInt();
        obj.details(name,age);
        obj.details("ram",21);


    }
}
