package edu.ccrm.config;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.format.DateTimeFormatter;

public final class AppConfig {

    // 1) The only instance (Singleton)
    private static final AppConfig INSTANCE = new AppConfig();

    // 2) Configuration fields
    private final Path dataDir = Paths.get("data");
    private final Path exportsDir = Paths.get("exports");
    private final Path backupsDir = Paths.get("backups");
    private final DateTimeFormatter backupTimestampFmt =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    // 3) Private constructor (prevents new AppConfig())
    private AppConfig() { }

    // 4) Public method to get the single instance
    public static AppConfig getInstance() {
        return INSTANCE;
    }

    // 5) Getters
    public Path getDataDir() {
        return dataDir;
    }
    public Path getExportsDir() {
        return exportsDir;
    }
    public Path getBackupsDir() {
        return backupsDir;
    }
    public DateTimeFormatter getBackupTimestampFmt() {
        return backupTimestampFmt;
    }
}

