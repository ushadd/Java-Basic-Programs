class Bank
{
    public int HDFC(String name,String address)
    {
        System.out.println("Name : "+name);
        System.out.println("Address : "+address);
        return 0;
    }
    public int HDFC(String name,String address,String AccNo,String IFSC)
    {
        System.out.println("Name : "+name);
        System.out.println("Address : "+address);
        System.out.println("AccNo : "+AccNo);
        System.out.println("IFSC : "+IFSC);
        return 0;
    }
}
public class MOverloading4
{
    public static void main(String[] args)
    {
        Bank obj = new Bank();
        System.out.println();
        obj.HDFC("Usha","Bengaluru","345678","SDFG56789");

    }
}
