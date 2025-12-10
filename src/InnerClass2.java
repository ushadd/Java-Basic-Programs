class outer1
{
    private int age = 20; // Variables are private then we follow object syntax
    public class inner1
    {
      int getValue()
      {
         return age;
      }
    }
}

public class InnerClass2
{
    public static void main(String[] args)
    {
        outer1 obj = new outer1();
        outer1.inner1 obj1 = obj.new inner1();
        System.out.println("Age  : " +obj1.getValue());

    }
}
