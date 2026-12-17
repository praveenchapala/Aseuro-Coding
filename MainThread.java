import java.util.*;
public class Main{
    public static void main(String args[]){

System.out.println("Thread name: " +
                           Thread.currentThread().getName());
}
  
}

//main


public class Main {
    public static void main(String[] args) {

        System.out.println("Main thread started");

        Thread t1 = new Thread(() -> {
            System.out.println("Child thread: " +
                               Thread.currentThread().getName());
        });

        t1.start();  
      try{
        t1.join(); // this join() method helps to get execute the child thread before main thread 
      }catch(Exception e){
        System.out.println("Exception is handled");
      }
        System.out.println("Main thread ended");
    }
}
