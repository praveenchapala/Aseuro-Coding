import java.util.*;
public class Mythread extends Thread{
    public void run(){
        for(int i=0;i<=3;i++){
            System.out.println("Thread is running:"+i);
            try{
                Thread.sleep(3000);
            }catch(InterruptedException e){
                System.out.println("Exception is handled");
            }
        }
    }
    public static void main(String args[]){
        Mythread thread=new Mythread();
        thread.start();
    }
    
}

//the output of this program will be Thread is running :0
//3seconds delay beacuase we used Thread.sleep();
//Thread is running :1
//3seconds delay
//Thread is running :2
//3seconds delay
//Thread is running :3
