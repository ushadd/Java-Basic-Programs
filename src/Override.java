class Parent1
{
 public void phone()
 {
     System.out.println("Nokia");
 }
}
class Learnerr extends Parent1
{
    public void phone()
    {
        System.out.println("Samusung");
    }
}
public class Override
{
    public static void main(String[] args)
    {
        Learnerr obj = new Learnerr();
        obj.phone();
    }
}
