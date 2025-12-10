interface bird1
{
    void bird(String name, int age);
}
interface bird2 extends bird1
{
    void peacock(String color);
}
interface bird3 extends bird2
{
    void parrot(String color);
}
class Bird123 implements bird1,bird2,bird3
{
    public void bird(String name, int age)
    {
        System.out.println();
        System.out.println("Name of the bird : " + name+ " " +"Age is : " +age);
    }
    public void peacock(String color)
    {
        System.out.println("Peacock " +
                "Color is : "+color);
    }
    public void parrot(String color)
    {
        System.out.println("Parrot color is : "+color);
    }
}

public class HierInhierInterface
{
    public static void main(String[] args)
    {
        Bird123 b = new Bird123();
        b.bird("Sparrow",3);
        b.peacock("blue with green");
        b.parrot("green");
    }

}
