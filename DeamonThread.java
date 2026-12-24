class HelperThread extends Thread {

    public void run() {
        while (true) {
            System.out.println("Helper started its work");

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println("Helper was Interrupted");
                return;
            }
        }
    }
}

public class Main {
    public static void main(String args[]) {

        HelperThread thread = new HelperThread();

        thread.setDaemon(true);
        thread.start();

        System.out.println("Main Thread is Doing its task");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Main Thread is Done");
    }
}
