interface p
{
    void greet();
}
class q implements p
{
    public void greet()
    {
        System.out.println("Interface in java");
    }
}

public class Interface
{
    public static void main(String[] args)
    {
        q obj = new q();
        obj.greet();
    }

}
