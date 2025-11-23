import java.util.Scanner;
//FACTORIAL
class Factorial
{
	public static int factorial(int n)
	{
		if(n==1)
		{
			return 1;
		}
		else
		{
			return n*factorial(n-1);
		}
	}
}
class simplePrograms
{
	public static void main(String args[])
	{
		Scanner s= new Scanner(System.in);
		System.out.println("Enter a number to know the factorial : ");
		int x=s.nextInt();
		int num = Factorial.factorial(x);
		System.out.println("Factorial of "+x+" is : "+num);
	}
}

//PRIME NUMBERS
/*class simplePrograms
{
	public static void main(String args[])
	{
		Scanner s= new Scanner(System.in);
		System.out.println("Enter the range of numbers to know prime numbers blw them : ");
		int x=s.nextInt();
		int y=s.nextInt();
		int i,j;
		System.out.println("Prime numbers in given range are : ");
		if(x<1||y<1||x>y)
		{
			System.out.println("Invalid number "+x);
			return;
		}
		for(i=x;i<=y;i++)
		{
			boolean isPrime=true;
			for(j=2;j<=Math.sqrt(i);j++)
			{
				if(i%j==0)
				{
					isPrime=false;
					break;
				}
			}
			if(isPrime)
			{
				System.out.println(i+" ");
			}				
		}
	}
		
}*/

//SUM OF NATURAL NUMBERS
/*class simplePrograms
{
	public static void main(String args[])
	{
		Scanner s= new Scanner(System.in);
		System.out.println("Enter the limit : ");
		int l=s.nextInt();
		if(l<1)
		{
			System.out.println("Enter a +ve number");
			return;
		}
		int i,sum=0;
		for(i=1;i<=l;i++)
		{
			sum=sum+i;
		}
		System.out.println("The sum of natural numbers up to "+l+" is "+sum);
	}
}

//ARMSTRONG
/*class Armstrong
{
	int armstrong(int n)
	{
		if(n<1)
		{
			return -1;
		}
		int sum=0;
		while(n!=0)
		{
			int digit=n%10;
			sum += digit*digit*digit;
			n=n/10;

		}
		return sum;
	}
}
class simplePrograms
{
	public static void main(String args[])
	{
		Armstrong a = new Armstrong();
		Scanner s= new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n=s.nextInt();
		int res=a.armstrong(n);
		if(res==-1)
		{
			System.out.println("Please enter a +ve number");
		}
		else if(res==n)
		{
			System.out.println(n+" is a Armstrong number");
		}
		else 
		{
			System.out.println(n+" is not a Armstrong number");
		}
	}
}*/






