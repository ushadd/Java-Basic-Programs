class Dog
{
    String name= "Pinky";
    int age =2;
    String color="white";
}
class Cat // we can create multiple classes in file
{
    String name = "cutty";
    int age = 4;
    String color="black";
}
public class OOPs
{
    public static void main(String[] args)
        {
        Dog d=new Dog();
        Dog d1=new Dog(); // we can create the multiple objects for one class
             Cat c=new Cat();
        System.out.println("Name of dog is : "+d1.name+" "+"Age is : "+d.age+" "+"Color is : "+d.color);
        System.out.println("Name of cat is : "+c.name+" "+"Age is : "+c.age+" "+"Color is : "+c.color);
        }
}
