public class TypeCasting {
    static void main() {
        byte b=12; //1
        int i = b; //4 implicit
        double a=12;
        byte j =(byte)a; // explicit (byte is taken because the by comparing two data types)
        System.out.println(i);
        System.out.println(j);
    }

}
