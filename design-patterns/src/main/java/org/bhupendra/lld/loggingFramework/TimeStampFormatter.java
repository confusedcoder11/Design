package org.bhupendra.lld.loggingFramework;

import java.text.SimpleDateFormat;

public class TimeStampFormatter implements Formatter {

    @Override
    public String format(LogLevel level, String msg) {
        String timeStamp= new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS")
                .format(new java.util.Date());;
        return timeStamp+" ["+level+"] "+msg;
    }
}
