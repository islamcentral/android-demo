package com.goraqt.utils;

import android.content.Context;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class LogUtils {

    public static void writeLogToFile(Context context, String logMessage) {
        try {
            // Directory: /storage/emulated/0/Android/data/your.package.name/files/Logs/
            File logDir = new File(context.getExternalFilesDir(null), "Logs");
            if (!logDir.exists()) {
                logDir.mkdirs();
            }
            // Log file
            File logFile = new File(logDir, "goraqt_app_log.txt");
            FileWriter writer = new FileWriter(logFile, true); // true = append mode
            writer.append("[").append(java.time.LocalDateTime.now().toString()).append("] ")
                    .append(logMessage).append("\n");
            writer.flush();
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
