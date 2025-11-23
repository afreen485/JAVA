class SharedBuffer 
{
    private int item;
    private boolean isEmpty = true;

    public synchronized void produce(int value) 
    {

        while (!isEmpty) {
            try 
	    {
                wait();
            } 
	    catch(InterruptedException e) 
	    {
                Thread.currentThread().interrupt();
                System.out.println("Producer was interrupted.");
            }
        }

        item = value;
        isEmpty = false;
        System.out.println("Produced: " + item);
        
                notify();
    }


    public synchronized void consume() 
    {
         while (isEmpty) 
        {
            try 
	    {
                wait();
            } 
	    catch (InterruptedException e) 
	    {
                Thread.currentThread().interrupt();
                System.out.println("Consumer was interrupted.");
            }
        }

        System.out.println("Consumed: " + item);
        isEmpty = true;
        
        notify();
    }
}

class Producer implements Runnable 
{
    private SharedBuffer buffer;

    public Producer(SharedBuffer buffer) 
    {
        this.buffer = buffer;
    }

    public void run() 
    {
        int i = 0;
        while (true) 
        {
            buffer.produce(i++);
            try 
   	    {
                Thread.sleep(500); // Pause for a while to simulate time taken for producing
            } 
	    catch (InterruptedException e) 
	    {
                Thread.currentThread().interrupt();
                System.out.println("Producer was interrupted.");
            }
        }
    }
}

class Consumer implements Runnable 
{
    private SharedBuffer buffer;

    public Consumer(SharedBuffer buffer) 
    {
        this.buffer = buffer;
    }

    public void run() 
    {
        while (true) 
	{
            buffer.consume();
            try 
 	    {
                Thread.sleep(1000); 
            } 
	    catch (InterruptedException e) 
	    {
                Thread.currentThread().interrupt();
                System.out.println("Consumer was interrupted.");
            }
        }
    }
}

public class ProducerConsumer
{
    public static void main(String[] args) 
    {
        SharedBuffer buffer = new SharedBuffer();
        
        Thread producerThread = new Thread(new Producer(buffer));
        Thread consumerThread = new Thread(new Consumer(buffer));
        
        producerThread.start();
        consumerThread.start();
    }
}