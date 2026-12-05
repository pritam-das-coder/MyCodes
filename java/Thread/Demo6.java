public class Demo6 {
    public static void main(String[] args) {
        // Thread.State
        // Thread new stage

        Thread maiThread = Thread.currentThread();

        Thread t1 = new Thread(() -> {
            System.out.println("Name of current thread is " + Thread.currentThread().getName());
            System.out.println("Main thread state " + maiThread.getState());
        });
        System.out.println(t1.getState()); // NEW

        // Runnable stage
        t1.start();

        System.out.println(t1.getState()); // RUNNABLE

        try{
            Thread.sleep(2000);
        }
        catch(Exception e) {}

        System.out.println(t1.getState()); // TERMINATED
    }
}
// Thread lifecycle