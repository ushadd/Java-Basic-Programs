class Person {
    String name = "Pinky";
    int age = 21;
    String address = "Bengaluru";
}
public class Oops4 {
    public static void main(String[] args) {
        Person p = new Person();
        System.out.println("Name of the Person is : "+p.name);
        System.out.println("Age of the Person is : "+p.age);
        System.out.println("Address of the Person is : "+p.address);
    }
}
