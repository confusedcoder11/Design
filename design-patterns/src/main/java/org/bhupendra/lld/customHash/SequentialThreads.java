package org.bhupendra.lld.customHash;

public class SequentialThreads {
    public static void main(String[] args) throws InterruptedException {
        PrinterTask printerTask = new PrinterTask();

        Thread t1 = new Thread(()->{
            try {
                printerTask.print("A");
            }catch (Exception e){}
        });
        Thread t2 = new Thread(()->{
            try {
                printerTask.print("B");
            }catch (Exception e){}
        });
        Thread t3 = new Thread(()->{
            try {
                printerTask.print("C");
            }catch (Exception e){}
        });


        t1.start();t1.join();
        t2.start();t2.join();
        t3.start();t3.join();
    }
}
