/*class tryVthFinal
{
	public static void main(String args[])
	{
		int x=10,y;
		y=x/0;
		System.out.println(y);
	}
}*/

/*class tryVthFinal
{
	public static void main(String args[])
	{
		int x,y;
		try
		{
			x=10;
		//System.out.println(x);
		//try
		//{
			y=x/0;
			System.out.println(x);
			System.out.println(y);
		}
		
		catch(ArithmeticException e)
		{
			System.out.println("Error:Division by zero is not allowed\n");
			//System.out.println(e);
		}
		catch(Exception e)
		{
			System.out.println("Other error\n");
			//System.out.println(e);
		}

		//System.out.println("Successfully error found\n");
		finally
		{
			y=20;
			System.out.println(y);
			int i;
			for(i=0;i<5;i++)
			{
				System.out.println(i);
			}
		}
	}
}*/

class tryVthFinal
{
	public static void main(String args[])
	{
		int x=10,y;
		System.out.println(x);
		try
		{
			y=x/0;
			//System.out.println(x);
			//System.out.println(y);
		}
		
		catch(ArithmeticException e)
		{
			//System.out.println(e.toString());
			//System.out.println(e.getMessage());
			e.printStackTrace();
		}
		catch(Exception e)
		{
			//System.out.println("Other error\n");
			System.out.println(e);
		}
	}
}

