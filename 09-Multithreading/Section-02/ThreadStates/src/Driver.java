// class StudentLabels{
//     public static final String enrolled = "STUDENT_ENROLLED";
//     public static final String applied = "STUDENT_APPLIED";
//     public static final String graduated = "STUDENT_GRADUATED";
// }

import java.lang.Thread.State;

enum StudentLabels {
    ENROLLED,
    APPLIED,
    GRADUATED
}

public class Driver {
    public static void main(String[] args) throws InterruptedException{

        // StudentLabels.graduated

        // StudentLabels label = StudentLabels.APPLIED;
        Runnable task = () -> {
            try {
                System.out.println("Starting task");
                Thread.sleep(5000);
                System.out.println("Ending task");

            } catch (Exception e){}
        };

        Thread t1 = new Thread(task);

        State curState;

        curState = t1.getState();
        System.out.println("#1 Current State was " + curState);
        t1.start();
        
        curState = t1.getState();
        System.out.println("#2 Current State was " + curState);
        
        Thread.sleep(1000);
        curState = t1.getState();
        System.out.println("#3 Current State was " + curState);

        
        t1.join();

        curState = t1.getState();
        System.out.println("#4 Current State was " + curState);

        // try {

        //     // t1.start();
        // }catch (IllegalThreadStateException itse){
        //     System.out.println("oopsies illegal thread state");
        //     System.out.println(itse);
        // }

        Thread t2 = new Thread(task);
        t2.start();




    }
}