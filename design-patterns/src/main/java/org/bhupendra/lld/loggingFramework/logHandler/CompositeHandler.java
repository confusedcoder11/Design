package org.bhupendra.lld.loggingFramework.logHandler;

import java.util.ArrayList;
import java.util.List;

public class CompositeHandler implements LogHandler {
    private List<LogHandler> handlers;
    public CompositeHandler(List<LogHandler> handlers) {
        this.handlers = handlers;
    }
    public CompositeHandler() {
        this.handlers = new ArrayList<>();
    }
    public void addHandler(LogHandler handler) {
        this.handlers.add(handler);
    }


    @Override
    public void log(String msg) {
        handlers.forEach(handler -> handler.log(msg));
    }
}
