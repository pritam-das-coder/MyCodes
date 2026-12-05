public class Demo9 {
    public static void main(String[] args) {
        // Thread mainThread = Thread.currentThread();

        Thread t1 = new Thread(() -> {
            while(true){
                System.out.println("Running...");
                // System.out.println(mainThread.getState());
            }
        });

        t1.setDaemon(true);
        t1.start();

        try{
            Thread.sleep(2000);
        }
        catch(InterruptedException e) {}

        return;
    }
}
