interface OPerations11
{
    default int demmo3(int a, int b) // default only accepts the int,float,... not the void
    {
        return a+b;
    }
    static void  greet() //
    {
        System.out.println("Static method in java");
    }
}
class Interface12 implements OPerations11
{

}
public class Interface2 {
    public static void main(String[] args) {
        Interface12 obj = new Interface12();
        System.out.println(obj.demmo3(9, 7));
        OPerations11.greet();

    }
}
