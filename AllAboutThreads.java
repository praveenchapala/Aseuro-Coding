import java.util.*;
public class Main{
    public static void main(String args[]){
        Thread mainthread=Thread.currentThread(); //this is the method to check the current thread to get reference for the meain thread 
        System.out.println("Main Thread Priority:"+mainthread.getPriority());//this method use to check the current priority of the thread it checks the current default priority of the thread
      
        mainthread.setPriority(Thread.MAX_PRIORITY); // here we are setting main thread priority to the maximum
        System.out.println("Main thread Priority Set:"+mainthread.getPriority()); // again we are checking weather the thread priority has been set or not
        System.out.println(mainthread.getPriority());
        System.out.println("Main Thread Executing Main tasks");
    }



  public class threadsleepdemo{
    public static void main(String args[]){
        System.out.println("Order received Preparing...."); //in the console after printing order received preparing 
      //it willl take delay of 3000 milliseconds and later it will go to the next statement to execute 
      //so it is useful whenever we want thread to delay some seconds we can set it by using Thread.sleep(); method
        try{
            Thread.sleep(3000);
        }catch(InterruptedException e){
            System.out.println("Thread Is Interupted");
        }
        System.out.println("Order is ready");
        }
    }

}
