class Car
{
    String name = "Jagwar";
    int price = 10000000;
    String color = "White";
    int model = 2025;
    String regno = "KA03LB2002";
}
class Bike
{
    String name = "Dio";
    int price = 2000000;
    String color = "Blue";
    int model = 2025;
    String regno = "KA03LB1242";
}
public class Oops3 {
    public static void main(String[] args) {
        Car c=new Car();
        Bike b=new Bike();
        System.out.println("Name of the car is : "+c.name+" " +"Price is :"+c.price+" "+"Colour is : "+c.color+ " "+"MOdel is : "+c.model+ " "+"Regno is : "+c.regno+" ");
        System.out.println("Name of the car is : "+b.name+" " +"Price is :"+b.price+" "+"Colour is : "+b.color+ " "+"MOdel is : "+b.model+ " "+"Regno is : "+b.regno+" ");
    }
}
