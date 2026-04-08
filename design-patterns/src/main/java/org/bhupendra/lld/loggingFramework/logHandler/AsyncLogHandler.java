package org.bhupendra.lld.loggingFramework.logHandler;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class AsyncLogHandler implements LogHandler {
    private LogHandler handler;
    private Thread thread;
    private BlockingQueue<String> queue;


    public AsyncLogHandler(LogHandler handler) {
        this.handler = handler;
        this.queue = new LinkedBlockingQueue<>();

        this.thread = new Thread(() -> {
            try {
                while (true) {
                    String msg = queue.take();
                    handler.log(msg);
                }
            }
            catch (Exception e){
                e.getLocalizedMessage();
            }
        });

        this.thread.setDaemon(true);
        this.thread.start();
    }


    @Override
    public void log(String msg) {
        queue.offer(msg);
    }
}
