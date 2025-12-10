
class Interest1
{
    public float interest(int p,float r)
    {
        return p*r/100;
    }
    public float  interest(int p,float t,float r)
    {
        return p*t*r/100;
    }
}

public class MOverloading3
{
    public static void main(String[] args)
    {
        Interest1 obj = new Interest1();
        System.out.println();
        System.out.println("Interest : " +obj.interest(1,2));
        System.out.println("Simple Interest : " +obj.interest(1,2,3));
    }
}
