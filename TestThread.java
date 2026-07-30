public class TestThread {
    public static void main(String[] args) {
        OddThread oddThrear = new OddThread();
        EvenThread evenThread = new EvenThread();
        Thread thread1 = new Thread(oddThrear);
        Thread thread2 = new Thread(evenThread);
        thread1.start();
        try {
            thread1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        thread2.start();
    }
}
