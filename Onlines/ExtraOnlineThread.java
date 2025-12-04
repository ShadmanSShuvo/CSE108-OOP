/*Complete the following Java code that finds the maximum of a 1000-element integer array using an array of 5 threads in parallel. You cannot write any more classes, but you can add variables, constructors, and other methods.*/

import java.util.Random;

class ParallelMax implements Runnable {
    // your code here
}

public class ExtraOnlineThread {
    public static void main(String[] args) {
        Random random = new Random();
        int [] numbers = new int[1000];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt();
        }
        ParallelMax [] parallelMax = new ParallelMax[5];
        // your code here
    }
}