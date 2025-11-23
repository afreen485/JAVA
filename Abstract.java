/*An abstract class cannot be instantiated and is used to declare common characteristics for subclasses. It can have both abstract methods (without a body) and 
concrete methods (with a body).
Features of Abstract Classes
Abstract Methods: Methods that are declared without an implementation.
Concrete Methods: Methods that have an implementation.
Constructors: Can have constructors, which are called when a subclass is instantiated.
Fields: Can have instance variables.*/

//can do using parameters but parameters also must declared in abstract method also and all is same.
/*In Java, the @Override annotation is used to indicate that a method in a subclass is intended to override a method in its superclass (or implement an 
abstract method in an abstract class or interface). The @Override annotation is a form of metadata that provides several benefits, such as improving code 
readability, catching errors at compile-time, and helping the Java compiler to validate method overriding behavior. */
abstract class Books
{
	abstract void display(int id);
	abstract int getId();
	void print()
	{
		System.out.println("This book is available in library.");
	}
}

class python extends Books
{
	int id=98;
	void display(int id)
	{
		System.out.println("PYTHON CRASH COURSE is a python book. iD = "+id);
	}
	@Override
	int getId()
	{
		return id;
	}
}
public class Abstract
{
	public static void main(String args[])
	{
		python p=new python();
		p.display(18);
		p.print();
	}
}

/*Polymorphism and abstract classes are fundamental concepts in Java that promote flexibility and reusability in code. 
Polymorphism allows methods to do different things based on the object it is acting upon, while abstract classes provide a blueprint for other classes to follow.*/