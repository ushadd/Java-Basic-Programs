class cat
{
    String name;
    String color;
    cat(String name,String color)
    {
      this.name=name;
      this.color=color;
    }
    public void cdetails()
    {
        System.out.println();
        System.out.println("Name of the Dog is " + name);
        System.out.println("Color is " + color);
    }
}
class kitten extends cat
{
    int age;
    kitten(String name,String color,int age) {
        super(name,color);
        this.age = age;
    }
    public void cdetails()
    {
        System.out.println();
        System.out.println("Name of the Cat is " + name);
        System.out.println("Color is " + color);
        System.out.println("Age is " + age);
    }

}

public class Inheritance3
{
    public static void main(String[] args)
    {
       kitten k = new kitten("Cuty","white",5);
       k.cdetails();
    }
}
