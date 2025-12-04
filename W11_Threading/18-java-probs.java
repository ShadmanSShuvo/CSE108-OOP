/*

1. Write a Java program demonstrating a race condition while incrementing a shared counter with two threads.
2. Fix the above race condition using a synchronized method.
3. Create a shared bank account where two threads perform deposit and withdrawal with synchronization.
4. Create a thread-safe counter using synchronized methods with increment and get methods
5. Create a program where multiple threads append data to a shared StringBuffer safely.
6. Demonstrate the difference between sleep() and wait() in Java threads.
7. Write a Java program to demonstrate the use of notify() and wait() in producer-consumer implementation.
8. Create a thread that prints the Fibonacci sequence up to 20 terms.
9. Create two threads: one calculates the sum of even numbers up to 100, the other the sum of odd numbers up to 100.
10. Factorial
11. max and min from an array concurrently 
12. Create a program where multiple threads calculate squares of their thread index and store in a shared list safely.
13. Create a program to compute the average of an array using multiple threads safely.
14. Create a parallel word counter: each thread counts words in one file, and the main thread aggregates the total.
15. Simulate a simple ticket booking system where multiple threads try to book tickets concurrently.
16. Create a traffic light simulation where multiple threads change lights at intervals.
17. Write a program demonstrating thread interruption and handling InterruptedException.
18. Implement the producer-consumer problem using multiple producers and multiple consumers.

*/




// 1. Race condition demo
class Counter {
    int count = 0;
}

class RaceConditionDemo {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) counter.count++;
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) counter.count++;
        });
        t1.start(); t2.start(); t1.join(); t2.join();
        System.out.println("Race condition count: " + counter.count);
    }
}

// 2. Fix with synchronized method
class SafeCounter {
    private int count = 0;
    public synchronized void increment() { count++; }
    public int getCount() { return count; }
}

class FixedRaceCondition {
    public static void main(String[] args) throws InterruptedException {
        SafeCounter counter = new SafeCounter();
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) counter.increment();
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) counter.increment();
        });
        t1.start(); t2.start(); t1.join(); t2.join();
        System.out.println("Fixed count: " + counter.getCount());
    }
}

// 3. Shared bank account
class BankAccount {
    private int balance = 1000;
    public synchronized void deposit(int amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + ", Balance: " + balance);
    }
    public synchronized void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrew: " + amount + ", Balance: " + balance);
        } else {
            System.out.println("Insufficient funds for withdrawal of: " + amount);
        }
    }
}

class BankSimulation {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();
        Thread t1 = new Thread(() -> account.deposit(500));
        Thread t2 = new Thread(() -> account.withdraw(700));
        t1.start(); t2.start(); t1.join(); t2.join();
    }
}

// 4. Thread-safe counter
class ThreadSafeCounter {
    private int count = 0;
    public synchronized void increment() { count++; }
    public synchronized int get() { return count; }
}

// 5. Safe StringBuffer append
class SharedBuffer {
    public static void main(String[] args) throws InterruptedException {
        StringBuffer buffer = new StringBuffer();
        Runnable task = () -> {
            for (int i = 0; i < 100; i++) buffer.append(Thread.currentThread().getName());
        };
        Thread t1 = new Thread(task); Thread t2 = new Thread(task);
        t1.start(); t2.start(); t1.join(); t2.join();
        System.out.println("Buffer length: " + buffer.length());
    }
}

// 6. sleep() vs wait()
class SleepVsWait {
    public static void main(String[] args) throws InterruptedException {
        final Object lock = new Object();

        Thread sleeper = new Thread(() -> {
            try {
                Thread.sleep(1000);
                System.out.println("Slept for 1 sec");
            } catch (InterruptedException e) {}
        });

        Thread waiter = new Thread(() -> {
            synchronized (lock) {
                try {
                    lock.wait(1000);
                    System.out.println("Waited for 1 sec");
                } catch (InterruptedException e) {}
            }
        });

        sleeper.start(); waiter.start();
        sleeper.join(); waiter.join();
    }
}

// 7. Producer-consumer using wait/notify
class Buffer {
    private int data;
    private boolean empty = true;

    public synchronized void produce(int value) throws InterruptedException {
        while (!empty) wait();
        data = value; empty = false;
        System.out.println("Produced: " + value);
        notify();
    }

    public synchronized int consume() throws InterruptedException {
        while (empty) wait();
        empty = true;
        System.out.println("Consumed: " + data);
        notify();
        return data;
    }
}

class ProducerConsumer {
    public static void main(String[] args) {
        Buffer buffer = new Buffer();
        Thread producer = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                try { buffer.produce(i); } catch (InterruptedException ignored) {}
            }
        });
        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                try { buffer.consume(); } catch (InterruptedException ignored) {}
            }
        });
        producer.start(); consumer.start();
    }
}


// Continued from previous implementations...

// 8. Fibonacci with one thread
class FibonacciThread extends Thread {
    public void run() {
        int a = 0, b = 1;
        System.out.print("Fibonacci: " + a + " " + b + " ");
        for (int i = 2; i < 20; i++) {
            int c = a + b;
            System.out.print(c + " ");
            a = b;
            b = c;
        }
        System.out.println();
    }
}

// 9. Even and odd sum threads
class EvenOddSum {
    public static void main(String[] args) throws InterruptedException {
        final int[] evenSum = {0};
        final int[] oddSum = {0};

        Thread evenThread = new Thread(() -> {
            for (int i = 0; i <= 100; i += 2) evenSum[0] += i;
        });

        Thread oddThread = new Thread(() -> {
            for (int i = 1; i <= 100; i += 2) oddSum[0] += i;
        });

        evenThread.start(); oddThread.start();
        evenThread.join(); oddThread.join();

        System.out.println("Even sum: " + evenSum[0]);
        System.out.println("Odd sum: " + oddSum[0]);
    }
}

// 10. Factorial with thread
class FactorialThread extends Thread {
    private int number;
    public FactorialThread(int number) { this.number = number; }
    public void run() {
        long fact = 1;
        for (int i = 2; i <= number; i++) fact *= i;
        System.out.println("Factorial of " + number + " is " + fact);
    }
}

// 11. Max and Min concurrently
class MaxMinFinder {
    public static void main(String[] args) throws InterruptedException {
        int[] arr = {7, 2, 10, 5, 1, 8};
        final int[] max = {arr[0]}, min = {arr[0]};

        Thread maxThread = new Thread(() -> {
            for (int i : arr) if (i > max[0]) max[0] = i;
        });
        Thread minThread = new Thread(() -> {
            for (int i : arr) if (i < min[0]) min[0] = i;
        });

        maxThread.start(); minThread.start();
        maxThread.join(); minThread.join();

        System.out.println("Max: " + max[0] + ", Min: " + min[0]);
    }
}

// 12. Thread squares to shared list safely
import java.util.*;
class SquareCalculator {
    public static void main(String[] args) throws InterruptedException {
        List<Integer> squares = Collections.synchronizedList(new ArrayList<>());
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            final int index = i;
            Thread t = new Thread(() -> squares.add(index * index));
            threads.add(t); t.start();
        }
        for (Thread t : threads) t.join();
        System.out.println("Squares: " + squares);
    }
}

// 13. Average using multiple threads
class AverageCalculator {
    public static void main(String[] args) throws InterruptedException {
        int[] arr = {4, 8, 15, 16, 23, 42};
        int threadsCount = 3;
        double[] partialSums = new double[threadsCount];
        Thread[] threads = new Thread[threadsCount];
        int len = arr.length / threadsCount;

        for (int i = 0; i < threadsCount; i++) {
            final int start = i * len;
            final int end = (i == threadsCount - 1) ? arr.length : start + len;
            final int idx = i;
            threads[i] = new Thread(() -> {
                for (int j = start; j < end; j++) partialSums[idx] += arr[j];
            });
            threads[i].start();
        }
        for (Thread t : threads) t.join();

        double total = 0;
        for (double s : partialSums) total += s;
        System.out.println("Average: " + total / arr.length);
    }
}

// 14. Parallel word counter (simulate with text)
import java.io.*;
class WordCounter extends Thread {
    private File file;
    private int count;
    public WordCounter(File file) { this.file = file; }
    public void run() {
        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNext()) {
                sc.next(); count++;
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
    public int getCount() { return count; }
}

// 15. Ticket booking simulation
class TicketBooking {
    private int seats = 1;
    public synchronized void book(String name) {
        if (seats > 0) {
            System.out.println(name + " booked a seat");
            seats--;
        } else {
            System.out.println("No seats for " + name);
        }
    }
}

class TicketBookingApp {
    public static void main(String[] args) {
        TicketBooking booking = new TicketBooking();
        Runnable task = () -> booking.book(Thread.currentThread().getName());
        new Thread(task, "Alice").start();
        new Thread(task, "Bob").start();
    }
}

// 16. Traffic light simulation
class TrafficLight extends Thread {
    private String[] colors = {"Red", "Green", "Yellow"};
    public void run() {
        int i = 0;
        while (true) {
            System.out.println("Light: " + colors[i % 3]);
            try { Thread.sleep(1000); } catch (InterruptedException e) { break; }
            i++;
        }
    }
}

// 17. Thread interruption
class InterruptDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                System.out.println("Thread was interrupted!");
            }
        });
        t.start(); Thread.sleep(1000); t.interrupt();
    }
}

// 18. Producer-consumer with multiple producers and consumers
class MultiBuffer {
    private Queue<Integer> queue = new LinkedList<>();
    private final int CAPACITY = 5;

    public synchronized void produce(int value) throws InterruptedException {
        while (queue.size() == CAPACITY) wait();
        queue.add(value);
        System.out.println("Produced: " + value);
        notifyAll();
    }

    public synchronized int consume() throws InterruptedException {
        while (queue.isEmpty()) wait();
        int val = queue.poll();
        System.out.println("Consumed: " + val);
        notifyAll();
        return val;
    }
}

class MultiProducerConsumer {
    public static void main(String[] args) {
        MultiBuffer buffer = new MultiBuffer();

        Runnable producer = () -> {
            for (int i = 0; i < 10; i++) {
                try { buffer.produce(i); } catch (InterruptedException ignored) {}
            }
        };

        Runnable consumer = () -> {
            for (int i = 0; i < 10; i++) {
                try { buffer.consume(); } catch (InterruptedException ignored) {}
            }
        };

        new Thread(producer).start();
        new Thread(producer).start();
        new Thread(consumer).start();
        new Thread(consumer).start();
    }
}
