package com.assignment.utils;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LoggerUtil {
    private static LoggerUtil instance;
    private FileWriter writer;

    private LoggerUtil() {
        try {
            writer = new FileWriter("report.txt", true);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static LoggerUtil getInstance() {
        if (instance == null) {
            instance = new LoggerUtil();
        }
        return instance;
    }

    public synchronized void log(String text) {
        try {
            writer.write("[" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + "] " + text + "\n");
            writer.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void close() {
        try {
            if (writer != null) writer.close();
        } catch (IOException ignored) {}
    }
}
