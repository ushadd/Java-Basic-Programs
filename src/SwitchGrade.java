import java.util.Scanner;

public class SwitchGrade {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the marks from");
        int grade= input.nextInt();
        switch(grade) {
            case 100:
                    System.out.println("A grade");
                    break;
            case 80:
                    System.out.println("B grade");
                    break;
            case 70:
                    System.out.println("C grade");
                    break;
            default:
                System.out.println("Fail");
                break;
        }
    }
}
