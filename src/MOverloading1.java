import java.util.Scanner;

class Maths
{
    public int area(int a)
    {
       return a*a;
    }
    public int area(int l,int b)
    {
        return l*b;
    }
    public double area(double r)
    {
        return 3.14*r*r;
    }
}

public class MOverloading1
{
    public static void main(String[] args)
    {
       Maths obj = new Maths();
        System.out.println("Area of triangle" +obj.area(5));
        System.out.println("Area of triangle" +obj.area(3,7));
        System.out.println("Area of triangle" +obj.area(5.0d));
    }
}
