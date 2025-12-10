import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Student Marks between the 0 to 100: ");
        int marks = input.nextInt();
        if(marks>90){
            System.out.println("The student grade is A");
        }
        else if(marks>80){
            System.out.println("The student grade is B");
        }
        else if(marks>70){
            System.out.println("The student grade is C");
        }
        else if(marks>60){
            System.out.println("The student grade is D");
        }
        else{
            System.out.println("The student is failed");
        }
    }
}
