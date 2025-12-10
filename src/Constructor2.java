import java.util.Scanner;

class person1 // interview question
{
    String name1;
    int age1;
    person1(String name,int age)
    {
        name1=name;
        age1=age;
    }
    public void details()
    {
        System.out.println();
        System.out.println("Name :"+name1);
        System.out.println("Age :"+age1);
    }
}

public class Constructor2
{
    public static void main(String[] args)
    {
        person1 obj = new person1("Usha",20);
        obj.details();

    }
}
