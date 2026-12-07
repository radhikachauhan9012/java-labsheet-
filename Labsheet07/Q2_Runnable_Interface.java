// Q2: Rewrite Q1 using the Runnable interface.
class Q2_Runnable_Interface implements Runnable {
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
        Thread t = new Thread(new Q2_Runnable_Interface());
        t.start();
    }
}
