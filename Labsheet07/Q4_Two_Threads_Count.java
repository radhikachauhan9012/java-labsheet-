// Q4: Create two threads that print their names and counts from 1 to 5.
class CountTask implements Runnable {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " : " + i);
        }
    }
}

public class Q4_Two_Threads_Count {
    public static void main(String[] args) {
        Thread t1 = new Thread(new CountTask(), "Thread-One");
        Thread t2 = new Thread(new CountTask(), "Thread-Two");

        t1.start();
        t2.start();
    }
}
