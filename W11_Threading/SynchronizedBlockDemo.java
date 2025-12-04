class SharedResource {
    void methodWithSynchronizedBlock() {
        System.out.println(Thread.currentThread().getName() + " is executing non-critical section.");
        synchronized (this) {
            System.out.println(Thread.currentThread().getName() + " is in synchronized block.");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class SynchronizedBlockDemo {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();
        Thread t1 = new Thread(() -> resource.methodWithSynchronizedBlock(), "Thread-1");
        Thread t2 = new Thread(() -> resource.methodWithSynchronizedBlock(), "Thread-2");
        t1.start();
        t2.start();
    }
}