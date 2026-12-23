public class downloadtask implements Runnable{
    public void run(){
        for(int i=0;i<=10;i++){
            try{
                Thread.sleep(2000);
            }catch(InterruptedException e){
                System.out.println("Download was Interrupted");
                return;
            }
            System.out.println("Downloaded"+i*10+"%");
            if(Thread.currentThread().isInterrupted()){
                System.out.println("Download was interrupted by the user");
                return;
            }
        }
        System.out.println("Download was completed Successfully");
    }
}
public class Main{
    public static void main(String args[]){
        Thread task=new Thread(new downloadtask());
        task.start();
        try{
            Thread.sleep(2000);
        }catch(InterruptedException e){
            e.printStackTrace();
        }
        System.out.println("User decides to interupt the task");
        task.interrupt();
    }
}
