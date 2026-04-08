package org.bhupendra.lld.loggingFramework.logHandler;

public class ConsoleHandler implements LogHandler {

    @Override
    public void log( String msg) {
        System.out.println(msg);
    }
}
