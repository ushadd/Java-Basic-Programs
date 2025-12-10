 class outer4 {
     void demo() {
         class inner {
             void dem0() {
                 System.out.println("Method Local Inner class");
             }
         }
         inner obj1 = new inner();
         obj1.dem0();
     }
 }

public class MethodlocalInnerClass
{
    public static void main(String[] args)
    {
        outer4 obj = new outer4();
        obj.demo();
    }
}
