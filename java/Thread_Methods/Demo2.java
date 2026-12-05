public class Demo2 {
    public static void main(String[] args) throws InterruptedException{
        System.out.println("Main thread starts");

        // Thread mainThread = Thread.currentThread();

        Thread t1 = new Thread(() -> {
            try{
                Thread.sleep(2000);
            }
            catch(InterruptedException e){}
            // System.out.println("Main thread : "+mainThread.getState());
            System.out.println("Thread-0 starts");
        });

        t1.start();

        // t1.join(); // WAITING
        t1.join(1000); // TIMED_WAITING

        System.out.println("Main thread ends");
    }
}
/*
Main thread starts
Main thread ends
Thread-0 starts
*/