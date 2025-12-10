class College
{
   String collegeName;
   String address;
   College(String collegeName, String address)
   {
       this.collegeName = collegeName;
       this.address = address;
   }
   public void display()
   {
       System.out.println("College name is : "+collegeName);
       System.out.println("Address is : "+address);
   }
}
class Department1 extends College
{
    String depid2;
    String deptName;
    Department1(String depid2,String deptName,String collegeName, String address)
    {
        super(collegeName,address);
        this.depid2 = depid2;
        this.deptName = deptName;
    }
    public void display()
    {
        System.out.println("Department name is : "+deptName);
        System.out.println("Department ID is : "+depid2);
    }
}
class Student extends Department1
{
    String StudentName;
    int rollno;
    Student(String StudentName,int rollno,String depid2,String deptName,String collegeName,String address)
    {
        super(depid2,deptName,collegeName,address);
        this.StudentName = StudentName;
        this.rollno = rollno;
    }
    public void display()
    {
        System.out.println();
        System.out.println("Student name is : "+StudentName);
        System.out.println("Student roll no is : "+rollno);
        System.out.println("Department ID is : "+depid2);
        System.out.println("Department is : "+deptName);
        System.out.println("College name is : "+collegeName);
        System.out.println("College Address is : "+address);
    }
}
public class MulInheritance
{
    public static void main(String[] args)
    {
       Student s = new Student("usha",02,"5","CS","IIFA college","Bengaluru");
       s.display();
    }
}
