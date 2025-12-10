class Learner
{
    String name1;
    int age1;
    float CGPA1;

    Learner(String name,int age,float CGPA)
    {
        name1=name;
        age1=age;
        CGPA1=CGPA;
    }
    public void display()
    {
        System.out.println();
        System.out.println("Name :"+name1);
        System.out.println("Age :"+age1);
        System.out.println("CGPA :"+CGPA1);
    }
}

public class Constructor3
{
    public static void main(String[] args)
    {
        Learner obj=new Learner("Usha",20,8.93f);
        obj.display();
    }
}
