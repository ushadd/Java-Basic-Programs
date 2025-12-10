class Encap1
{
    private String name = "usha";
    private int age = 20;
    public void setName(String name1)
    {
        name = name1;
    }
    public void setAge(int age1)
    {
        age = age1;
    }
    public String getName()
    {
        return name;
    }
    public int getAge()
    {
        return age;
    }

}

public class Encapsulation1 {
    public static void main(String[] args) {
        Encap1 obj = new Encap1();
        obj.setName("cuty");
        obj.setAge(21);
        System.out.println(obj.getName());
        System.out.println(obj.getAge());
    }
}
