import java.util.Scanner;
class TataStrive {
    String course_name;
    String course_code;
    int duration;
    TataStrive(String CourseName,String CourseCode,int Duration) {
       course_name = CourseName;
       course_code = CourseCode;
       duration = Duration;
    }
    public void Tdetails(String address,String PhNO)
    {
        System.out.println();
        System.out.println("course name is "+course_name);
        System.out.println("course code is "+course_code);
        System.out.println("duration is "+duration);
        System.out.println("Phone Number :"+PhNO);
        System.out.println("Address :"+address);
    }
}
public class Constructor5 {
    public static void main(String[] args) {

        TataStrive T1 = new TataStrive("Java","JFS00001",4);
        T1.Tdetails("Veeranapalya","9742280808");
        System.out.println();



    }
}
