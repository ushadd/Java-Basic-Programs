public class Exception1
{
    public static void main(String[] args)
    {
        int arr[]={1,5,6,7,8};
        try
        {
                System.out.println(arr[5]);
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println(e);
        }
        finally
        {
            System.out.println();
        }
    }
}
