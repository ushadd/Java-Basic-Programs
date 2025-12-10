 class JavaFullStack
{
    public void greet()
    {
        System.out.println("Hello Java Deleveloper"); //when void is used in method we have create the sop in the method body
    }
    public int add(int a, int b)
    {
        return a+b; // when return type is defined int , float, we hv to return the 'return' statement
    }
    public int sub(int a, int b)
    {
        return a-b;
    }
}
public class MulMethods {
    public static void main(String[] args)
    {
        JavaFullStack obj = new JavaFullStack();
        obj.greet();
        int r =  obj.add(5,6);
        System.out.println(r);
        int q =  obj.sub(5,6);
        System.out.println(q);
    }

}
