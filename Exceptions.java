import java.util.Scanner;

class Exceptions
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		String s=new String("Java is a programming language.");
		try
		{ 
			System.out.println(s.substring(40));
			try
			{
				int list[]=new int [8];
				System.out.println("Enter 2 values to do division : \n");
				list[2]=sc.nextInt();
				list[4]=sc.nextInt();
				list[3]=list[2]/list[4];
				System.out.println("The required division of numbers : "+list[3]);
			}
			catch(ArithmeticException e)
			{
				System.out.println(e.toString());
			}
			catch(ArrayIndexOutOfBoundsException r)
			{
				System.out.println(r.toString());
			}
			//System.out.println(s.substring(40));
		}
		catch(StringIndexOutOfBoundsException a)
		{
			System.out.println(a.toString());
		}
	}
}