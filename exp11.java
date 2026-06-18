import java.util.Scanner;
class exp11
{
    public static void main(String args [])
    {
        Scanner sc=new Scanner(System.in);
        try
        {
            System.out.println("enter the num1:");
            String n1=sc.nextLine();
            System.out.println("enter the num2");
            String n2=sc.nextLine();
            int i1=Integer.parseInt(n1);
            int i2=Integer.parseInt(n2);
            int res=i1/i2;
            System.out.println(res);
            int arr[]={1,2,3,};
            System.out.println(arr[5]);


        }
        catch(NumberFormatException e)
        {
            System.out.println("enter integer value");

        }
        catch(ArithmeticException e)
        {
            System.out.println("divide by zero");
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("array index not present");
        }
        finally
        {
             sc.close();
            System.out.println("program executed");
           

        }
    }
}