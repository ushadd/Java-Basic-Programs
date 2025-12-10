class Parent11
{
   public int Mobile(String Name, String RAM,String ROM, String model,int price)
   {
       System.out.println("Mobile Name : " + Name);
       System.out.println("RAM : " + RAM);
       System.out.println("Mobile ROM : " + ROM);
       System.out.println("Mobile model : " + model);
       System.out.println("Mobile price : " + price);
       return 0;
   }
}
class  Child11 extends Parent11
{
    public int Mobile(String Name,String RAM,String ROM, String model,int price)
    {
        System.out.println();
        System.out.println("Mobile Name : "+Name);
        System.out.println("RAM : "+RAM);
        System.out.println("Mobile ROM : "+ROM);
        System.out.println("Mobile model : "+model);
        System.out.println("Mobile price : "+price);
        return 0;
    }
    public int Laptop(String Name, String RAM,String ROM,String model,int price)
    {
        System.out.println();
        System.out.println("Laptop Name : "+Name);
        System.out.println("RAM : "+RAM);
        System.out.println("Laptop ROM : "+ROM);
        System.out.println("Laptop model : "+model);
        System.out.println("Laptop price : "+price);
        return 0;

    }
}
public class Override2
{
    public static void main(String[] args)
    {
        Child11 obj2 = new Child11();
        obj2.Mobile("OOPO A5 PRO","128GB","8GB","CPH2695",25000);
        obj2.Laptop("HP","12GB","512G","intelcore",45000);
    }
}
