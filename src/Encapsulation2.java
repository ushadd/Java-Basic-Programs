class Students {
    private String name;
    private String collegeName;
    private int rollNo;
    private String address;
    public void setName(String name) {
        this.name = name;
    }
    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }
    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getName() {
        return name;
    }
    public String getCollegeName() {
        return collegeName;
    }
    public int getRollNo() {
        return rollNo;
    }
    public String getAddress() {
        return address;
    }

}

public class Encapsulation2
{
    public static void main(String[] args)
    {
        Students obj = new Students();
        obj.setName("Usha");
        obj.setCollegeName("IIFA");
        obj.setRollNo(123);
        obj.setAddress("Bangalore");
        System.out.println(obj.getName());
        System.out.println(obj.getCollegeName());
        System.out.println(obj.getRollNo());
        System.out.println(obj.getAddress());

    }
}
