abstract class Birds
{
    String name;
    String color;
    Birds(String name,String color)
    {
        this.name=name;
        this.color=color;
    }
    abstract void bird2(String name,String color,int age);
}
class Dogs extends Birds
{
    Dogs(String name,String color)
    {
        super(name,color);
        System.out.println();
        System.out.println("Bird name is : "+name);
        System.out.println("Bird color is : "+color);
    }
     public void Dog1(String name,String breed,int age)
    {
        System.out.println();
        System.out.println("Dog name is "+name);
        System.out.println("Dog breed is "+breed);
        System.out.println("Dog age is "+age);
    }
    void bird2(String name,String color,int age)
    {
        System.out.println();
        System.out.println("Bird name is : "+name);
        System.out.println("Bird color is : "+color);
        System.out.println("Bird age is : "+age);
    }

}

public class Abstract3
{
    public static void main(String[] args)
    {
        Dogs obj=new Dogs("Sparrow","Brown");
        obj.bird2("Parrot","Green",3);
        obj.Dog1("Cuty","Hybrid",5);
    }

}
