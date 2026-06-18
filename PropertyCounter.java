import java.util.*;
class PropertyCounter {
int countByProperty(List<Integer> list, String property)
     {
        int count = 0;
        for (int num : list)
         {
            if (property.equals("even") && num % 2 == 0) count++;
            else if (property.equals("odd") && num % 2 != 0) count++;
            else if (property.equals("prime") && isPrime(num)) count++;
        }
        return count;
    }
     boolean isPrime(int number)
    {
        if (number < 2) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }

    public int countPalindromes(List<String> list)
    {
        int count = 0;
        for (String str : list) {
            if (str.equals(new StringBuilder(str).reverse().toString())) count++;
        }
        return count;
    }

    public static void main(String[] args)
    {
        PropertyCounter pc = new PropertyCounter(); // Create an instance of the class

        List<Integer> numbers = Arrays.asList(2, 3, 4, 5, 6, 7, 8, 9, 11, 121);
        System.out.println("Even numbers: " + pc.countByProperty(numbers, "even"));
        System.out.println("Odd numbers: " + pc.countByProperty(numbers, "odd"));
        System.out.println("Prime numbers: " + pc.countByProperty(numbers, "prime"));

        List<String> words = Arrays.asList("madam", "racecar", "hello", "level", "world");
        System.out.println("Palindromes: " + pc.countPalindromes(words));
    }
}
