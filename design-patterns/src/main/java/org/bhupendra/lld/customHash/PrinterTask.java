package org.bhupendra.lld.customHash;

public class PrinterTask
{
    public synchronized void print(String msg){
        System.out.println("Printing the message" +msg);
    }
}
