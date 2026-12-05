public class Demo8 {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            System.out.println("Custom thread running");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Custom-2 thread running");
        });

        t1.start();
        t2.start();
        t2.setPriority(10);

        System.out.println(t1.getPriority());
        System.out.println(t2.getPriority());
        System.out.println(Thread.currentThread().getPriority());
    }
}
