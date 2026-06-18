import java.util.Scanner;

class exp
{
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        try
         {
            System.out.println("Enter Num1: ");
            String input1 = s.nextLine();
            System.out.println("Enter Num2: ");
            String input2 = s.nextLine();
            int num1 = Integer.parseInt(input1);
            int num2 = Integer.parseInt(input2); 
            int result = num1 / num2;
            System.out.println("The result of division is: " + result);
            int arr[] = {1, 2, 3};
            System.out.println("Accessing element at index 5: " + arr[5]);

        } 
        catch (NumberFormatException e)
         {
            System.out.println("Exception: Invalid input! Please enter integers.");
        } 
        catch (ArithmeticException e) {
            System.out.println("Exception: Division by zero is not allowed.");
        } 
        catch (ArrayIndexOutOfBoundsException e) 
        {
            System.out.println("Exception: Array index is out of bounds.");
        } finally
        {
            s.close();
            System.out.println("Program execution completed.");
        }
    }
}
