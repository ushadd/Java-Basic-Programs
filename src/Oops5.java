class Employee {
    String Emp_name;
    String Emp_id ;
    int Emp_salary;
}
class Department
{
    String Dep_id = "D4" ;
    String Dep_name = "Development";
}
public class Oops5 {
    public static void main(String args[]) {
        Employee e = new Employee();
        String Emp_name = "Usha";
        String Emp_id = "EMP15671";
        String Emp_salary = "7LPA";
        Department d = new Department();
        System.out.println();
        System.out.println("Name of the Employee is : "+Emp_name);
        System.out.println("Employee's ID : "+Emp_id);
        System.out.println("Salary of the Employee is : "+Emp_salary);
        System.out.println();
        System.out.println("Name of the Department is : "+d.Dep_name);
        System.out.println("ID of the Department is : "+d.Dep_id);

    }
}
