class Dog1
{
    String color;
    Dog1(String color)
    {
        this.color = color;
    }
    public void ddetails()
    {
        System.out.println("color is " + color);
    }
}
class BabyDog extends Dog1
{
    String name;
    BabyDog(String name,String color)
    {
        super(color);
        this.name = name;
    }
    public void bdetails()
    {
        System.out.println();
        System.out.println("Name of the Dog is " + name);
        System.out.println("Color is " + color);
    }

}

public class Inheritance2
{
    public static void main(String[] args)
    {
        BabyDog obj = new BabyDog("Charlie","White");
        obj.bdetails();
    }
}
