import javax.swing.*;
class Car1
{
   String fuel_type;
   int no_seats;
   Car1(String fuel_type,int no_seats)
   {
       this.fuel_type=fuel_type;
       this.no_seats=no_seats;
   }
   public void display()
   {
       System.out.println();
       System.out.println("Fuel type is : "+fuel_type);
       System.out.println("Number of seats is : "+no_seats);
   }
}
class BMW extends Car1
{
    String colour;
    int price;
    int model;
    BMW(String fuel_type,int no_seats,String colour,int price,int model)
    {
        super(fuel_type,no_seats);
        this.colour=colour;
        this.price=price;
        this.model=model;
    }
    public void display()
    {
        System.out.println(" **** BMW **** ");
        System.out.println("Colour is : "+colour);
        System.out.println("Price is : "+price);
        System.out.println("Model is : "+model);
    }
}
class Safari extends Car1
{
    String colour;
    int price;
    int model;
    Safari(String fuel_type,int no_seats,String colour,int price,int model)
    {
        super(fuel_type,no_seats);
        this.colour=colour;
        this.price=price;
        this.model=model;
    }
    public void display()
    {
        System.out.println();
        System.out.println("Fuel type is : "+fuel_type);
        System.out.println("Number of seats is : "+no_seats);
        System.out.println(" **** Safari ***** ");
        System.out.println("Colour is : "+colour);
        System.out.println("Price is : "+price);
        System.out.println("Model is : "+model);
    }
}
public class HerInheritance
{
    public static void main(String[] args)
    {
        Car1 obj = new Car1("Disel",5);
        obj.display();
        BMW obj1 = new BMW("Gas",4,"white",1000000,2025);
        obj1.display();
        Safari obj2 = new Safari("Disel",4,"Black",2000000,2024);
        obj2.display();
    }
}
