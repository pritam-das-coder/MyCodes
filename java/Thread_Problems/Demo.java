public class Demo{
    public static void main(String args[]) throws InterruptedException{
        Counter c1 = new Counter();

        Thread t1 = new Thread(() -> c1.increment());
        Thread t2 = new Thread(() -> c1.increment());

        t1.start();
        t2.start();

        Thread.sleep(2000);

        System.out.println(c1.count);
    }
}

class Counter{
    int count = 0;

    void increment(){
        count++;
    }
}

// race condition