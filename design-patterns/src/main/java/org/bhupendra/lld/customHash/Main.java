package org.bhupendra.lld.customHash;

public class Main {
    public static void main(String[] args) {
        Printer printer = new Printer();

        Thread t1 = new Thread(()->{
            try {
                printer.printOdd();
            }catch (InterruptedException e){

            }
        });

        Thread t2 = new Thread(()->{
            try {
                printer.printEven();
            }catch (InterruptedException e){

            }
        });

        t1.start();
        t2.start();
    }
}
