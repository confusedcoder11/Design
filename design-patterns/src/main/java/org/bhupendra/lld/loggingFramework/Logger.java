package org.bhupendra.lld.loggingFramework;

public class Logger {
    private LogConfig logConfig;

    private static Logger instance;

    private Logger(LogConfig logConfig) {
        this.logConfig = logConfig;
    }


    public static synchronized Logger getInstance(LogConfig logConfig) {
        if(instance == null) {
            instance= new Logger(logConfig);
        }
        return instance;
    }

    private synchronized void log(LogLevel level, String msg) {
        if (level.ordinal() >= logConfig.getLevel().ordinal()) {
            String formatted = logConfig.getFormatter().format(level, msg);
            logConfig.getLogHandler().log(formatted);
        }
    }

    public void DEBUG(String msg) {
        log(LogLevel.DEBUG, msg);
    }

    public void WARN(String msg){
        log(LogLevel.WARN, msg);
    }
    public void INFO(String msg){
        log(LogLevel.INFO, msg);
    }

    public void ERROR(String msg){
        log(LogLevel.ERROR, msg);
    }


}
