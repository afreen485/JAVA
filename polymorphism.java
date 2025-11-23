/*Polymorphism allows objects to be treated as instances of their parent class rather than their actual class. It enables a single action to behave 
differently based on the object that it is acting upon.object/interface/method taking many forms*/

//COMPILE-TIME POLYMORPHISM (Method OVERLOADING):STATIC BINDING/STATIC POLYMOROHISM
/*o Achieved by defining multiple methods with the same name but different parameters.*/

/*class MathOperation 
{
	int add(int a, int b,int c) 
	{
		return a + b + c;
	}
	double add(double a, double b) 
	{
		return a + b;
	}
}

public class polymorphism
{
	public static void main(String args[])
	{
		MathOperation m =new MathOperation();

		System.out.println("From first method , addition = " + m.add(7,7,7));
		System.out.println("From second method , addition = " + m.add(7.0,8.0));
	}
}*/

/*RUN-TIME POLYMORPHISM (Method OVERRIDING):DYNAMIC BINDING/DYNAMIC POLYMORPHISM
o Achieved when a subclass provides a specific implementation of a method that is already defined in its superclass.*/
	
/*class MathOperation 
{
	void add(int a,int b)
	{
		System.out.println("parent class : "+(a+b));
	}
}
class addition extends MathOperation 
{
	void add(int a,int b)
	{
		System.out.println("child class : "+(a+b));
	}
}
public class Polymorphism
{
	public static void main(String args[])
	{
		MathOperation a =new addition();
		a.add(5,6);
		addition a =new addition();
		a.add(5,6);
	}
}*/

class polymorphism
{
	int min,hours,sec;
	void print()
	{
		hours=10;
		sec=15;
		min=30;
		System.out.println("hours="+hours+"\nsecond="+sec+"\nminute="+min);
	}
	int print(int x)
	{
		//x=5;
		hours=x;
		min=15;
		System.out.println("hours="+hours+"\nminute="+min);
		return x;
	}
	public static void main(String[] args)
	{
		polymorphism o=new polymorphism();
		o.print();
		int s=o.print(50);
		System.out.println(s);
	}
} 