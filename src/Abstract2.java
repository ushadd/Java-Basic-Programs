abstract class demo
{
    String name;
    demo(String name)
    {
        this.name=name;
    }
    abstract void display();
}
class demo3 extends demo
{
   demo3(String name)
    {
        super(name);
    }
    void display()
    {
        System.out.println(name);
    }
}

public class Abstract2
{
    public static void main(String[] args)
    {
        demo3 obj=new demo3("abc");
        obj.display();

    }
}
