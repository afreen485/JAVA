/*Garbage collection in Java is a process by which the Java Virtual Machine (JVM) automatically removes objects that are no longer referenced by 
the application, thereby freeing up memory. To demonstrate garbage collection in Java, we can create a program that generates objects, makes them 
eligible for garbage collection, and then explicitly calls the garbage collector.*/

public class GarbageCollection 
{

    public static void main(String[] args) 
    {
        GarbageCollection g1 = new GarbageCollection();
        GarbageCollection g2 = new GarbageCollection();

        g1 = null;
        g2 = null;

        // Requesting JVM to run Garbage Collector
        System.gc();

        try 
        {
            Thread.sleep(20000);
        } 
        catch (InterruptedException e) 
        {
            e.printStackTrace();
        }

        System.out.println("Garbage collection requested.");
    }

    // Override finalize() method to see when an object is being garbage collected
    @Override
    protected void finalize() throws Throwable //throwable is a super class of all errors and exceptions
    {
        System.out.println("Garbage collected for object: " + this);
    }
}/*The default implementation of the toString() method for an object prints the class name followed by the @ symbol and the object's
 hashcode in hexadecimal form. Since this is an object, the toString() method is implicitly called, providing a string representation of the object.*/
