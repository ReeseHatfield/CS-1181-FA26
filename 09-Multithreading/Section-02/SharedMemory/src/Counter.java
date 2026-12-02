public class Counter {
    private int count = 0;

    public int getCount(){
        return this.count;
    }
    
    public synchronized void increment(){
        int curCount = this.count;

        int newCount = curCount + 1;
        // System.out.println(count);
        this.count = newCount;

    }
}
