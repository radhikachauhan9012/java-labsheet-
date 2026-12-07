// Q3: Display the main thread name and priority, change its name, and display it again.
public class Q3_Main_Thread_Details {
    public static void main(String[] args) {
        Thread t = Thread.currentThread();

        System.out.println("Current thread name: " + t.getName());
        System.out.println("Thread priority: " + t.getPriority());

        t.setName("Radhika-Main-Thread");
        System.out.println("Updated thread name: " + t.getName());
    }
}
