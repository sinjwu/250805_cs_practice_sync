public class Buffer {
    private int item;
    private boolean available = false;
    public synchronized void produce(int value) throws InterruptedException {
        while (available) {
            wait();
        }
        item = value;
        available = true;
        System.out.println("생산됨: " + value);
        notify();
    }
    public synchronized int consume() throws InterruptedException {
        while(!available) {
            wait();
        }
        available = false;
        System.out.println("소비됨: " + item);
        notify();
        return item;
    }
}
