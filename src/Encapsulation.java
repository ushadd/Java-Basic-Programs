class Encap
{
    private String name = "Usha";
    private int age = 20;
    public String getName()
    {
        return name;
    }
    public int getAge() {
        return age;
    }

}

public class Encapsulation
{
    public static void main(String[] args)
    {
      Encap obj =  new  Encap();
      System.out.println(obj.getName());
        System.out.println(obj.getAge());

    }
}
