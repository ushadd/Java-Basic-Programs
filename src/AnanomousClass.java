import java.lang.Override;

abstract class demo123
{
    abstract int add(int a, int b);
}

public class AnanomousClass
{
    public static void main(String[] args)
    {
        demo123 obj = new demo123()
        {
          @Override
          int add(int a, int b) {
              return a + b;
          }
        };
        System.out.println(obj.add(10, 20));
    }

}
