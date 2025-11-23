// This program contains an error and will not compile.
/*class ThrowsDemo 
{
	static void throwOne() 
	{
		System.out.println("Inside throwOne.");
		throw new IllegalAccessException("demo");
	}
	public static void main(String args[]) 
	{
		throwOne();
	}
}*7

// This is now correct.
/*class ThrowsDemo 
{
	static void throwOne() throws IllegalAccessException 
	{
		System.out.println("Inside throwOne.");
		throw new IllegalAccessException("demo");
	}
	public static void main(String args[]) 
	{
		try 
		{
			throwOne();
		} 
		catch (IllegalAccessException e) 
		{
			System.out.println("Caught " + e);
		}
	}
}*/

/*import java.util.Scanner;
class Throwkeyword
{
	public static void main(String args[]) 
	{
		try 
		{
			Scanner s = new Scanner(System.in);
			System.out.println("Enter 2 values :");
			int x,y,res;
			x=s.nextInt();
			y=s.nextInt();
			if(y==0)
			{
				throw new ArithmeticException("Cannot divide by Zero");
			}
			res=x/y;
			System.out.println("Result = "+res);
		}
		catch(ArithmeticException e)
		{
			System.out.println(e.getMessage());
		}
	}
}*/

class CustomException extends Exception 
{
    public CustomException(String message) 
    {
        super(message);  // Call the constructor of the superclass (Exception) with the message
    }
}

class Throwkeyword 
{
    public static void main(String[] args) 
   {
        try 
        {
            checkNumber(5);
            checkNumber(-3);
        } 
	catch (CustomException e) 
	{
            System.out.println("Caught exception: " + e.getMessage());
    }
}

    public static void checkNumber(int number) throws CustomException 
   {
        if (number < 0) 
	{
            throw new CustomException("Number is negative");
        } 
	else 
	{
            System.out.println("Number is positive");
        }
    }
}