class Details
{
	private String name;
	private int age;
	public Details(String name,int age)
	{
		this.name=name;
		this.age=age;
	}

	public void display()
	{
		System.out.println("Name : "+name+"\nAge : "+age);
	}
	
	public Details getCurrentDetails()
	{
		return this;
	}
}
/*hashCode = unique integer value for an object.*/
class Thiskeyword
{
	public static void main(String args[])
	{
		Details d=new Details("Afreen",19);
		d.display();
		Details current=d.getCurrentDetails();
		System.out.println("Current instance object : "+current.hashCode());
		System.out.println("Original instance object : "+d.hashCode());
	}
}

		