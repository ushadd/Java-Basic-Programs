import java.util.Scanner;
class Vehicle
{
    String name1;
    String regno1;
    int price1;
    Vehicle(String name,String regno,int price)
    {
        name1=name;
        regno1=regno;
        price1=price;
    }
    public void Vdetails(String colour)
    {
        System.out.println();
        System.out.println("Name of the Vehicle :" +name1);
        System.out.println("Regno :" +regno1);
        System.out.println("Price :" +price1);
        System.out.println("Colour :" +colour);
    }
}
public class Constructor4 {
    public static void main(String[] args) {
        Vehicle obj1 = new Vehicle("BMW","KA0579",1000000);
        obj1.Vdetails("White");
    }
}
