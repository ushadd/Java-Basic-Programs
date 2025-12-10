class one
{
  public void parent()
  {
      System.out.println("Parent");
  }
}
class two extends one
{
    public void child1()
    {
        System.out.println("Child1");
    }
}
class three extends one
{
    public void child2()
    {
        System.out.println("Child2");
    }

}
public class HerarchialInheritance
{
    public static void main(String[] args)
    {
        three obj = new three();
        obj.child2();
        two obj1 = new two();
        obj1.child1();
        obj.parent();
    }

}
