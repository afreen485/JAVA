import java.util.Scanner;

public class datatypes 
{
    public static void main(String[] args) 
    {
        // Primitive data types
        int myInt = 9;
        double myDouble = myInt; // Automatic casting: int to double

        System.out.println("Primitive data types:");
        System.out.println("Integer: " + myInt);
        System.out.println("Double (after automatic casting from int): " + myDouble);

        // Type casting
        double myDouble2 = 9.78;
        int myInt2 = (int) myDouble2; // Manual casting: double to int

        System.out.println("Double: " + myDouble2);
        System.out.println("Integer (after manual casting from double): " + myInt2);

        // Wrapper classes
        Integer intWrapper = myInt; // Boxing: converting primitive to wrapper
        int primitiveInt = intWrapper; // Unboxing: converting wrapper to primitive

        System.out.println("Wrapper class (Integer): " + intWrapper);
        System.out.println("Unboxed primitive int: " + primitiveInt);

        // String conversion
        String intString = Integer.toString(myInt);
        String doubleString = Double.toString(myDouble2);

        System.out.println("String representation of integer: " + intString);
        System.out.println("String representation of double: " + doubleString);

        // String to primitive conversion
        String numberString = "123";
        int number = Integer.parseInt(numberString);

        System.out.println("Converted string to integer: " + number);

        // User input and conversions
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a float value: ");
        float userInputFloat = scanner.nextFloat();
        int floatToInt = (int) userInputFloat;

        System.out.println("User input float: " + userInputFloat);
        System.out.println("Float to integer conversion: " + floatToInt);

        // Closing the scanner
        scanner.close();
    }
}
