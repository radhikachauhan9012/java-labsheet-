// Q1: Create a thread by extending the Thread class and print the name 5 times.
class Q1_Thread_Extending extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Radhika Chauhan - " + i);
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted.");
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public static void main(String[] args) {
        Q1_Thread_Extending t = new Q1_Thread_Extending();
        t.start();
    }
}
