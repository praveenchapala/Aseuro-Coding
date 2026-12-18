public class Myrunnable implements Runnable{
    public void run(){
        for(int i=0;i<=5;i++){
            System.out.println("Runnable is running..."+i);
            try{
                Thread.sleep(3000);
            }catch(Exception e){
                System.out.println("Exception is handled");
            }
        }
    }
    public static void main(String args[]){
        Myrunnable runnable=new Myrunnable();
        Thread t1=new Thread(runnable);
        t1.start();
    }
}
