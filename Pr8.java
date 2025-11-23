abstract class Shape
{
    int a,b;
    Shape(int a,int b)
    {
        this.a=a;
        this.b=b;
    }
    abstract void printArea();
}

class Rectangle extends Shape
{
    Rectangle(int l,int b)
    {
        super(l,b);
    }
    void printArea()
    {
        System.out.println("Area of rectangle = "+a*b);
    }
}

class Triangle extends Shape
{
    Triangle(int b,int h)
    {
        super(b,h);
    }
    void printArea()
    {
        System.out.println("Area of triangle = "+0.5*a*b);
    }
}

class Circle extends Shape
{
    Circle(int r)
    {
        super(r,0);
    }
    void printArea()
    {
        System.out.println("Area of circle = "+Math.PI*a*a);
    }
}

public class Pr8
{
    public static void main(String args[])
    {
        Rectangle r=new Rectangle(2,3);
        Triangle t=new Triangle(5,2);
        Circle c=new Circle(6);

        r.printArea();
        t.printArea();
        c.printArea();
    }
}