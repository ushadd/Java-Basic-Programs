class vehicle1
{
    String color1;
    vehicle1(String color1)
    {
        this.color1 = color1;
    }
    public void display()
    {
        System.out.println("Color is " + color1);
    }
}
class car1 extends vehicle1
{
    String regno1;
    int price1;
    car1(String color1,String regno1,int price1)
    {
        super(color1);
        this.regno1 = regno1;
        this.price1 = price1;
    }
    public void display()
    {
        System.out.println("Regno is " + regno1);
        System.out.println("Price is " + price1);

    }
}
class bike1 extends car1
{
    String name;
    bike1(String name,String color1,String regno1,int price1)
    {
        super(color1,regno1,price1);
        this.name = name;
    }
    public void display()
    {
        System.out.println();
        System.out.println("Name is " + name);
        System.out.println("Color is " + color1);
        System.out.println("Price is " + price1);
        System.out.println("Reg no is " + regno1);
    }

}

public class MulInheitance1
{
    public static void main(String[] args)
    {
        bike1 b=new bike1("Dio","blue","KA03JG897",5000000);
        b.display();
    }
}
