class SharedResource {
    synchronized void synchronizedMethod() {
        System.out.println(Thread.currentThread().getName() + " is executing synchronizedMethod.");
        try {
            Thread.sleep(1000); // Simulate some work
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(Thread.currentThread().getName() + " finished synchronizedMethod.");
    }

    void nonSynchronizedMethod() {
        System.out.println(Thread.currentThread().getName() + " is executing nonSynchronizedMethod.");
    }
}

class MyThread extends Thread {
    SharedResource resource;

    MyThread(String name, SharedResource resource) {
        super(name);
        this.resource = resource;
    }
    @Override
    public void run() {
        resource.synchronizedMethod();
        resource.nonSynchronizedMethod();
    }
}

public class SynchronizationDemo {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();
        MyThread t1 = new MyThread("Thread-1", resource);
        MyThread t2 = new MyThread("Thread-2", resource);
        t1.start();
        t2.start();
    }
}