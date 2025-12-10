class Java11
{
    public void add(int a, int b)
    {
        System.out.println(a+b);
    }
    public void add(float c, float d)
    {
        System.out.println(c+d);
    }
}
public class MOverloading
{
    public static void main(String[] args)
    {
        Java11 obj = new Java11();
        obj.add(5,7);
        obj.add(6.9f,9.0f);
    }
}
