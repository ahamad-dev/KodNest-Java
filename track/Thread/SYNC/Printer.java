import java.util.concurrent.SynchronousQueue;

public class Printer implements Runnable {
    @Override 
    synchronized public void run(){
        try{
            String threadName=Thread.currentThread().getName();
            System.out.println(threadName+" Started using Printer");
            Thread.sleep(3000);
          
            System.out.println(threadName+" is using Printer");
            Thread.sleep(3000);
            System.out.println(threadName+" Stopped using Printer");
            Thread.sleep(3000);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
