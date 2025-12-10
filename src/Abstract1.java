abstract class Peerr
{
   abstract void Person(String name,int age);
}
class peerr1 extends Peerr
{
    public void Person(String name,int age)
    {
        System.out.println();
        System.out.println("Peer Name "+name+" "+age);
    }
}
public class Abstract1
{
    public static void main(String[] args)
    {
        peerr1 obj = new peerr1();
        obj.Person("Usha",20);
    }
}
