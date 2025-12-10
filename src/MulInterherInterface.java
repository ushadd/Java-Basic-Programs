interface GrandParent
{
    default int multiply(int a, int b)
    {
        return a*b;
    }
}
interface Parents extends GrandParent
{
    static void divide(int c, int d)
    {
        System.out.println(c/d);
    }
}
class children implements GrandParent, Parents
{
   public void multify(int a, int b)
    {
        System.out.println(a*b);
    }
}

public class MulInterherInterface
{
    public static void main(String[] args)
    {
        children obj = new children();
        obj.multify(1,2);
        Parents.divide(6,4);

    }
}
