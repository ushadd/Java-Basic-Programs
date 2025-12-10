import java.util.Scanner;

class IIFA
{
    String name = "Usha";
    int age = 21;
    int regno = 02;
    long mobno = 8618075183l;
}
public class Oops2
{
    public static void main(String[] args)
        {
        Scanner input = new Scanner(System.in);
        IIFA obj=new IIFA();
        System.out.print("Name is : "+obj.name+" "+""+"Age is :"+obj.age+" "+"Reg NO is : "+obj.regno+" "+"Mobile No is : "+obj.mobno);
        }

}
