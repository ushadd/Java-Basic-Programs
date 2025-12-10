import java.util.Scanner;

class company
{
    public int employee(String name, double salary,String role)
    {
       System.out.println(name+" "+salary+" "+role);
       return 0;

    }
    public int department(String dep, int depID)
    {
        System.out.println(dep+" "+depID);
        return 0;
    }
}
public class Methods2
{
    public static void main(String[] args)
    {
        company obj = new company();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Employee name");
        String name = sc.nextLine();
        System.out.println("Enter Employee Role");
        String role = sc.nextLine();
        System.out.println("Enter Employee Salary");
        double salary = sc.nextDouble();
        int i=obj.employee(name,salary,role);

        System.out.println();

        System.out.println("Enter Department Name");
        String dep = sc.nextLine();
        sc.nextLine();
        System.out.println("Enter Department ID");
        int depID = sc.nextInt();
        int j =obj.department(dep,depID);

    }
}
