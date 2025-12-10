class outer
{
   private class inner {
       public void innerMethod() {
           System.out.println("Inner class data");
       }
   }
void deatils()
{
    inner inner = new inner();
    inner.innerMethod();
}
}

public class InnerClass
{
    public static void main(String[] args)
    {
        outer obj = new outer();
        obj.deatils();
    }

}
