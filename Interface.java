/*Interface definition is same as class except that it 
consists of the methods that are declared have no method body.

 Access specifier is always public only, public access specifier indicates 
that the interface can be used by any class. Otherwise, the interface will 
accessible to class that are defined in the same package as in the 
interface.
 Interface keyword is used to declare the class as an interface
 Interface_name is the name of the interface and it is a valid identifier.
Note:
1. Interface methods are similar to the abstract classes so, that it cannot 
be instantiated.
2. Interface methods can also be accessed by the interface reference 
variable which refer to the object of subclasses. The method will be 
resolved at run time. This process is similar to the “super class 
reference to access a subclass object”
3. If a class includes an interface but does not fully implement the 
methods defined by that interface, then the class becomes abstract 
class and must be declared as abstract in the first line of its class 
definition.*/
//INTERFACE :
/*interface Shape
{
	double cal_Area();
	double cal_Perimeter();
}

class Circle implements Shape
{
	private double r;
	public Circle(double r)
	{
		this.r=r;
	}
	public double cal_Area()
	{
		return Math.PI*r*r;
	}
	public double cal_Perimeter()
	{
		return 2*Math.PI*r;
	}
}

class Rectangle implements Shape
{
	private double l,w;
	public Rectangle(double l,double w)
	{
		this.l=l;
		this.w=w;
	}
	public double cal_Area()
	{
		return l*w;
	}
	public double cal_Perimeter()
	{
		return 2*(l+w);
	}
}

class Interface
{
	public static void main(String args[])
	{
		Circle c=new Circle(5);
		Rectangle r=new Rectangle(4,7);
		System.out.println("Area of cirle is "+c.cal_Area());
		System.out.println("Perimeter of cirle is "+c.cal_Perimeter());
		System.out.println("Area of rectangle is "+r.cal_Area());
		System.out.println("Perimeter of rectangle is "+r.cal_Perimeter());
	}
}*/

//MULTIPLE INTERFACE :
/*interface Flyable 
{
	void fly();
}

interface Swimmable 
{
	void swim();
}

class Duck implements Flyable, Swimmable 
{
	public void fly() 
	{
		System.out.println("Duck is flying.");
	}

	public void swim() 
	{
		System.out.println("Duck is swimming.");
	}
}

public class Interface 
{
	public static void main(String[] args) 
	{
		Duck duck = new Duck();
		duck.fly();
		duck.swim();
	}
}*/

//HYBRID INTERFACE :

interface Printer 
{
	void print();
}

interface Scanner 
{
	void scan();
}

interface MultiFunctionDevice extends Printer, Scanner 
{
	void fax();
}

class MultiFunctionPrinter implements MultiFunctionDevice 
{
	public void print() 
	{
        	System.out.println("Printing document...");
    	}

    	public void scan() 
	{
       		System.out.println("Scanning document...");
    	}

   	public void fax() 
	{
        	System.out.println("Faxing document...");
    	}
}

public class Interface 
{
    	public static void main(String[] args) 
	{
        	MultiFunctionDevice mfd = new MultiFunctionPrinter();
        	mfd.print();
        	mfd.scan();
        	mfd.fax();
    }
}


