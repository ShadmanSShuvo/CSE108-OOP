class NewThread extends Thread {
    NewThread(String name) {
        super(name);
        start();
    }

    public void run() {
        try {
            for (int i = 5; i > 0; i--) {
                System.out.println(getName() + ": " + i);
                Thread.sleep(800);
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrupted.");
        }
        System.out.println(getName() + " exiting.");
    }
}

public class JoinAliveDemo {
    public static void main(String[] args) {
        NewThread t1 = new NewThread("Thread-1");
        NewThread t2 = new NewThread("Thread-2");

        System.out.println("Thread-1 is alive: " + t1.isAlive());
        System.out.println("Thread-2 is alive: " + t2.isAlive());

        try {
            System.out.println("Waiting for threads to finish...");
            t1.join(); // Main thread waits for t1 to complete
            t2.join(); // Main thread waits for t2 to complete
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("Thread-1 is alive: " + t1.isAlive());
        System.out.println("Thread-2 is alive: " + t2.isAlive());
        System.out.println("Main thread exiting.");
    }
}