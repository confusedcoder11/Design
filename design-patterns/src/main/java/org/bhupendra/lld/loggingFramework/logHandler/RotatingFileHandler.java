package org.bhupendra.lld.loggingFramework.logHandler;

import java.io.File;
import java.io.FileWriter;



public class RotatingFileHandler implements LogHandler {
    private String filePath;
    private long maxFileSizeInBytes;
    public RotatingFileHandler(String filePath,long maxFileSizeInBytes) {
        this.filePath = filePath;
        this.maxFileSizeInBytes = maxFileSizeInBytes;
    }
    private void rotateIfNeeded() {
        File file = new File(filePath);
        if (file.exists() && file.length() >= maxFileSizeInBytes) {
            File rotated = new File(filePath + "." + System.currentTimeMillis());
            if (!file.renameTo(rotated)) {
                System.err.println("Failed to rotate file.");
            }
        }
    }

    @Override
    public synchronized void  log(String msg) {
        rotateIfNeeded();
        try (FileWriter fw = new FileWriter(filePath, true)) {
            fw.write(msg + System.lineSeparator());
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
