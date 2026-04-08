package org.bhupendra.lld.customHash;

public class Printer {
    private int number=1;
    private final int max=10;

    public synchronized void printOdd() throws InterruptedException {
        while (number<=max){
            if (number % 2 == 0) {
                wait();
            }
            System.out.println("Odd: " + number++);
            notify();
        }
    }


    public synchronized void printEven() throws InterruptedException {
        while (number<=max) {
            if (number % 2 != 0) {
                wait();
            }
            System.out.println("Evnen: " + number++);
            notify();
        }
    }
}
