package edu.ccrm.io;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.Student;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles importing and exporting students data.
 * Supports CSV, JSON, and backup folder creation.
 */
public class ImportExportService {

    private final AppConfig config = AppConfig.getInstance();
    private final ObjectMapper mapper;

    public ImportExportService() {
        this.mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule()); // 👈 Add Java 8 date/time support
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS); // use ISO format
        mapper.enable(SerializationFeature.INDENT_OUTPUT); // pretty-print JSON
    }

    /**
     * Export students list to CSV file.
     */
    public void exportToCsv(List<Student> students, String fileName) throws IOException {
        Path file = config.getExportsDir().resolve(fileName);
        Files.createDirectories(file.getParent());
        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            writer.write("id,regNo,firstName,lastName,email,active,createdAt\n");
            for (Student s : students) {
                writer.write(s.getId() + "," +
                        s.getRegNo() + "," +
                        s.getFullName().getFirst() + "," +
                        s.getFullName().getLast() + "," +
                        s.getEmail() + "," +
                        s.isActive() + "," +
                        s.getCreatedAt() + "\n");
            }
        }
    }

    /**
     * Export students list to JSON file.
     */
    public void exportToJson(List<Student> students, String fileName) throws IOException {
        Path file = config.getExportsDir().resolve(fileName);
        Files.createDirectories(file.getParent());
        mapper.writeValue(file.toFile(), students);
    }

    /**
     * Import students from CSV file.
     * (Demo: currently just prints, but can be expanded to rebuild Student objects).
     */
    public List<Student> importFromCsv(String fileName) throws IOException {
        Path file = config.getExportsDir().resolve(fileName);
        List<Student> students = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line = reader.readLine(); // skip header
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                long id = Long.parseLong(parts[0]);
                String regNo = parts[1];
                String first = parts[2];
                String last = parts[3];
                String email = parts[4];
                boolean active = Boolean.parseBoolean(parts[5]);
                String createdAt = parts[6];

                System.out.println("Imported: " + id + " " + regNo + " "
                        + first + " " + last + " " + email
                        + " active=" + active + " createdAt=" + createdAt);
            }
        }
        return students;
    }

    /**
     * Create a backup folder with timestamp.
     */
    public Path createBackup() throws IOException {
        String timestamp = config.getBackupTimestampFmt().format(LocalDateTime.now());
        Path backupFolder = config.getBackupsDir().resolve("backup-" + timestamp);
        Files.createDirectories(backupFolder);
        return backupFolder;
    }
}

