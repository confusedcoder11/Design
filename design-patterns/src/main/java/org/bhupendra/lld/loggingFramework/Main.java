package org.bhupendra.lld.loggingFramework;

import org.bhupendra.lld.loggingFramework.logHandler.AsyncLogHandler;
import org.bhupendra.lld.loggingFramework.logHandler.CompositeHandler;
import org.bhupendra.lld.loggingFramework.logHandler.ConsoleHandler;
import org.bhupendra.lld.loggingFramework.logHandler.LogHandler;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        LogHandler console = new ConsoleHandler();
//        LogHandler rotatingFile = new RotatingFileHandler("/Users/b0s0h8j/Desktop/Design/design-patterns-java/design-patterns/src/main/java/org/bhupendra/lld/loggingFramework/app.log", 5 * 1024); // 5 KB max
        LogHandler composite = new CompositeHandler(Arrays.asList(console));

        AsyncLogHandler asyncLogHandler = new AsyncLogHandler(composite);

        Formatter formatter = new TimeStampFormatter();
        LogConfig config = new LogConfig(LogLevel.DEBUG, asyncLogHandler, formatter);

        Logger logger = Logger.getInstance(config);

        for (int i = 0; i < 10; i++) {
            logger.INFO("App started "+i);
            logger.DEBUG("Debugging some issue "+i);
            logger.WARN("Warning: something might be wrong %d".formatted(i));
            logger.ERROR("An error occurred %d".formatted(i));
        }

        // Sleep to allow background thread to flush logs
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}


    }
}
