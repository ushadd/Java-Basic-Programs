interface x
{
    static String name ="Usha";
    final int age = 21;
}
interface y extends x
{
   static void college(String name)
    {
        System.out.println(name);
    }
}
interface c extends y
{
    default void address(String address)
    {
        System.out.println(address);
    }
}
class z implements x,y,c
{
    public void  department(String name)
    {
        System.out.println(name);
    }
}


public class HierInhieriInterface
{
    public static void main(String[] args)
    {
        z obj = new z();
        System.out.println(x.name);
        System.out.println(x.age);
        y.college("IIFA");
        obj.address("Bengaluru");
        obj.department("cs");


    }
}
