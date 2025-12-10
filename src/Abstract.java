abstract class Demo00 //abstract class //this class is diplayed to user
{
    abstract void display();//abstract method
    abstract void show();
    void java() // Normal class ,it can be accessed by creating the object of  sub class
    {
        System.out.println("Java");
    }
}
class Demo1 extends Demo00 // this is hidden features or class
{
    void display()
    {
        System.out.println("Abstract Method1");
    }
    void show()
    {
        System.out.println("Abstract Method2");
    }
}

public class Abstract
{
    public static void main(String[] args)
    {
        Demo1 d = new Demo1();
        d.display();
        d.show();
        d.java();
    }

}
