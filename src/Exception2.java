import java.lang.Exception;

public class Exception2
{
    public static void main(String[] args)
    {
        try
        {
            String name=null;
            System.out.println(name);
        }
        catch (Exception e) // for one try block..multiple catch blocks can be used
        {
            System.out.println(e);
        }
        finally
        {
            System.out.println("Mandatory");
        }
    }
}
