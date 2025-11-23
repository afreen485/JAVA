/*A constructor in Java is a special method used to initialize objects. It is called when an object of a class is created and has the same name as the class. Constructors do not have a return type.
Key Features:
1.Initialization: Constructors initialize the object’s attributes.
2.No Return Type: Unlike methods, constructors do not have a return type.
3.Same Name as Class: The constructor’s name must match the class name.*/

/*DEFAULT CONSTRUCTOR : Provided by Java if no constructor is defined. It initializes object with default values.*/
//In public classes the file name and class name must be same for non-public class no need.if no constructor is provided it will intialize with null and 0.
class Student
{
	int id;
	String name;
	Student()
	{
		id=56;
		name="Afreen";
	}
	void display()
	{
		System.out.println("Name : "+name+"\nID :"+id);
	}
}
public class constructors
{
	public static void main(String args[])
	{
		Student s = new Student();
		s.display();
	}
}

//PARAMETERIZED CONSTRUCTOR : Takes parameters to initialize attributes.

/*class Student
{
	int id;
	String name;
	public Student(int id,String name)
	{
		this.id=id;
		this.name=name;
	}
	void display()
	{
		System.out.println("Name : "+name+"\nID :"+id);
	}
}
public class constructors
{
	public static void main(String args[])
	{
		Student s = new Student(56,"Afreen");
		s.display();
	}
}*/
