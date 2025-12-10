class parent // parent class
{
    public  void demo1() {
        System.out.println("Hello Parent Class");
    }
}
class  child extends parent // child class
{
    public void demo2() {

        System.out.println("Hello Child Class");
    }
}

public class Inheritance
{
    public static void main(String[] args)
    {
        child obj = new child(); // By creating the child class's Object we can access the parent class also
        obj.demo1();
        obj.demo2();
    }
}
