package threadd;

public class Runnablee implements Runnable 
{ 
    public void run( )  
    { 
        try
        { 
            // Displaying the thread that is running 
            System.out.println ("Thread " + 
          Thread.currentThread().getId() + 
                        " is finished"); 
            Thread.sleep(1000);
        } 
        catch (Exception e) 
        { 
            // Throwing an exception 
            System.out.println ("Exception is caught"); 
        } 
    } 

}
