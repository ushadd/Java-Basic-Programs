interface variables
{
    int i =10; // requires object or direct with the interface name
    static int j = 20; //  only static doesn't require the object ,it can accessed by interface
    final int k = 30; // requires object or direct with the interface name
}
class Variable1 implements variables{

}
public class Interface1
{
    public static void main(String[] args)
    {
        Variable1 obj = new Variable1();
        System.out.println(obj.i); // can be called or access by interface name
        System.out.println(variables.j); // only static doesn't require the object ,it can accessed by interface
        System.out.println(obj.k);  // can be called or access by interface name

    }
}
