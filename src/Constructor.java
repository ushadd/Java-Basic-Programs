class A
{
    A() //  No Argument constructor
    {
        System.out.println("Hello");
    }
    A(int a) //Parameterized Constructor
    {
        System.out.println(a);
    }
    A(int a,int b) // Parameterized Constructor
    {
        System.out.println(a);
        System.out.println(b);
    }

}

public class Constructor
{
    public static void main(String[] args) {
        A obj = new A();
        A obj1 = new A(3);
        A obj2 = new A(3,4);
    }

}
