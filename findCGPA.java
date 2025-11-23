class Student 
{
    	int rollno;
    	String name;
    	float m1, m2, m3;

    	Student(int rollno, String name, float m1, float m2, float m3) 
	{
        	this.rollno = rollno;
        	this.name = name;
        	this.m1 = m1;
        	this.m2 = m2;
        	this.m3 = m3;
    	}

    	class CGPA
	{
        	float calculateCGPA()
		{
            		 float cgpa = (m1 + m2 + m3)/30;
			 return cgpa;
        	}
    	}

    	void display() 
	{
        	CGPA cgpa = new CGPA();
        	System.out.println("Rollno: " + rollno + ", CGPA: " + cgpa.calculateCGPA());
    	}
}

public class findCGPA
{
    	public static void main(String[] args) 
	{
        	Student[] students = new Student[4];

        	students[0] = new Student(1, "Afreen", 8, 9, 9);
        	students[1] = new Student(2, "Uma", 8, 9, 8);
        	students[2] = new Student(3, "Keerthi", 9, 8, 9);
        	students[3] = new Student(4, "Affu", 7, 8, 9);

        	for (Student student : students) 
		{
            		student.display();
        	}
    	}
}