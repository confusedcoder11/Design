package org.bhupendra.lld.loggingFramework;

import lombok.Getter;
import lombok.Setter;
import org.bhupendra.lld.loggingFramework.logHandler.LogHandler;

public class LogConfig {
    @Setter
    @Getter
    private LogLevel level;
    @Getter
    private LogHandler logHandler;
    @Getter
    private Formatter formatter;

    public LogConfig(LogLevel level, LogHandler logHandler, Formatter formatter) {
        this.level = level;
        this.logHandler = logHandler;
        this.formatter = formatter;
    }
}
