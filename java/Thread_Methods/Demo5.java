public class Demo5 {
    public static void main(String[] args) throws InterruptedException{
        Thread t1 = new Thread(() -> {
            try{
                Thread.sleep(2000);
            }
            catch(InterruptedException e){
                System.out.println("Exception occurred");
            }
        });

        t1.start();

        Thread.sleep(1000);

        t1.interrupt();
    }
}
