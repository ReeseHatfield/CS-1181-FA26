public class Driver {


    private static volatile boolean stop = false;
    public static void main(String[] args) throws InterruptedException{
        // Foo.j;

        // Runnable task = () -> {
        //     System.out.println("Task started");
        //     int count = 0;
        //     while(!stop){
        //         count++;
        //     }

        //     System.out.println("Count was stopped at " + count);
        // };

        // Thread t1 = new Thread(task);
        // t1.start();

        // Thread.sleep(2000);

        // stopTimer();
        // System.out.println("Reached end of main");

        Counter c = new Counter();
        Runnable task = () -> {
            for(int i = 0; i < 10_000; i ++){
                c.increment();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();
        
        t1.join();
        t2.join();

        System.out.println("Counter value was: " + c.getCount());

    }

    public static void stopTimer(){

        Driver.stop = true;
        System.out.println("Stopped was flipped");
    }
}