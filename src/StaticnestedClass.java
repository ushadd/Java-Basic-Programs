class outer5
{
    static class inner7
    {
        void demo()
        {
            System.out.println("Static Nested Class");
        }
    }
}

public class StaticnestedClass
{
    public static void main(String[] args)
    {
        outer5.inner7 obj = new outer5.inner7();
        obj.demo();
    }
}
