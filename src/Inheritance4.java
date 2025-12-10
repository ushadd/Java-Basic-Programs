class A1
{
   public void demo1()
   {
       System.out.println("Grand Parent");
   }
}
class A2 extends A1
{
    public void  demo2()
    {
        System.out.println("Parent");
    }
}
class A3 extends A2 {
    public void demo3() {
        System.out.println("Child");
    }
}
public class Inheritance4
{
    public static void main(String[] args)
    {
        A3 a = new A3();
        a.demo1();
        a.demo2();
        a.demo3();
    }
}
