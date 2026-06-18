12import java.util.Scanner;

class exp1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        try 
        {
            System.out.print("Enter Num1: ");
            int num1 = Integer.parseInt(s.nextLine());
            System.out.print("Enter Num2: ");
            int num2 = Integer.parseInt(s.nextLine());
            System.out.println("The result of division is: " + (num1 / num2));
            int[] arr = {1, 2, 3};
            System.out.println("Accessing element at index 5: " + arr[5]);
        } 
        catch (NumberFormatException e) 
        {
            System.out.println("Error: Please enter valid integers.");
        } 
        catch (ArithmeticException e) 
        {
            System.out.println("Error: Division by zero is not allowed.");
        } 
        catch (ArrayIndexOutOfBoundsException e) 
        {
            System.out.println("Error: Array index out of bounds.");
        } 
        finally
        {
            s.close();
            System.out.println("Program execution completed.");
        }
    }
}
