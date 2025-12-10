interface first
{
    void add(int a, int b);
}
interface second
{
    void sub(int c, int d);
}
class FirstSecond implements first,second
{
    public void add(int a, int b) {
        System.out.println(a + b);
    }

    public void sub(int c, int d) {
        System.out.println(c - d);
    }
}
public class MultipleInheritance {
    public static void main(String[] args) {
      FirstSecond  obj = new FirstSecond ();
        obj.add(1, 2);
        obj.sub(4, 1);
    }
}
