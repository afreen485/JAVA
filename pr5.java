import java.util.Random;
class random extends Thread
{
    int data;
    Square s;
    Cube c;
    random(Square s,Cube c)
    {
        this.s=s;
        this.c=c;
    }
    public void run()
    {
        while(true)
        {
            Random r=new Random();
            data=r.nextInt(100);
            System.out.println("The data = "+data);
            if(data%2==0)
            {
                s.setData(data);
                s.run();
                try
                {
                    Thread.sleep(1000);
                }
                catch(InterruptedException e)
                {
                    System.out.println(e.toString());
                }
            }
            else
            {
                c.setData(data);
                c.run();
                try
                {
                    Thread.sleep(1000);
                }
                catch(InterruptedException e)
                {
                    System.out.println(e.toString());
                }
            }
        }
    }
}

class Square extends Thread
{
    int data;
    void setData(int data)
    {
        this.data=data;
    }
    public void run()
    {
        if(data%2==0)
        {
            System.out.println("The square of number : "+data*data);
        }
    }
}

class Cube extends Thread
{
    int data;
    void setData(int data)
    {
        this.data=data;
    }
    public void run()
    {
        if(data%2!=0)
        {
            System.out.println("The cube of number : "+data*data*data);
        }
    }
}

public class pr5
{
    public static void main(String args[])
    {
        Square s=new Square();
        Cube c=new Cube();
        random r=new random(s,c);

        r.start();
    }
}