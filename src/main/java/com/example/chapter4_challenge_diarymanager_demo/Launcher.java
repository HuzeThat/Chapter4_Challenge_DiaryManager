package com.example.chapter4_challenge_diarymanager_demo;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.zip.*;

public class Launcher {
    private static final Path ENTRIES_DIR = Paths.get("entries");
    private static final Path CONFIG_FILE = Paths.get("diary_config.ser");
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy_MM_dd_HH_mm_ss");

    private static class AppConfig implements Serializable {
        private static final long serialVersionUID = 1L;
        public int timesOpened;
    }

    private static AppConfig config;

    public static void main(String[] args) {
        loadConfig();
        config.timesOpened++;
        saveConfig();

        try {
            if (!Files.exists(ENTRIES_DIR)) {
                Files.createDirectory(ENTRIES_DIR);
            }
        } catch (IOException e) {
            System.out.println("Error initializing entries directory.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== PERSONAL DIARY MANAGER ===");
            System.out.println("1. Write Entry");
            System.out.println("2. Read Entry");
            System.out.println("3. Search Entries");
            System.out.println("4. Backup Diary (ZIP)");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1": writeEntry(scanner); break;
                case "2": readEntry(scanner); break;
                case "3": searchEntries(scanner); break;
                case "4": backupEntries(); break;
                case "5": System.out.println("Goodbye!"); return;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private static void writeEntry(Scanner scanner) {
        System.out.println("Enter your diary text. Type END on a new line to finish:");
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = scanner.nextLine();
            if (line.equals("END")) break;
            sb.append(line).append(System.lineSeparator());
        }

        String fileName = "diary_" + LocalDateTime.now().format(FORMATTER) + ".txt";
        Path filePath = ENTRIES_DIR.resolve(fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
            writer.write(sb.toString());
            System.out.println("Entry saved as: " + fileName);
        } catch (IOException e) {
            System.out.println("Failed to save diary entry.");
        }
    }

    private static void readEntry(Scanner scanner) {
        try {
            List<Path> entries = listEntries();
            if (entries.isEmpty()) {
                System.out.println("No entries found.");
                return;
            }

            for (int i = 0; i < entries.size(); i++) {
                System.out.println((i + 1) + ". " + entries.get(i).getFileName());
            }
            System.out.print("Choose entry number: ");

            int choice = Integer.parseInt(scanner.nextLine());
            if (choice < 1 || choice > entries.size()) {
                System.out.println("Invalid choice.");
                return;
            }

            Path fileToRead = entries.get(choice - 1);
            try (BufferedReader reader = Files.newBufferedReader(fileToRead)) {
                System.out.println("\n--- ENTRY CONTENT ---");
                reader.lines().forEach(System.out::println);
            }
        } catch (Exception e) {
            System.out.println("Error reading entries.");
        }
    }

    private static void searchEntries(Scanner scanner) {
        System.out.print("Enter keyword to search: ");
        String keyword = scanner.nextLine().toLowerCase();

        try {
            List<Path> entries = listEntries();
            boolean found = false;

            for (Path entry : entries) {
                List<String> lines = Files.readAllLines(entry);
                for (String line : lines) {
                    if (line.toLowerCase().contains(keyword)) {
                        System.out.println("Found in: " + entry.getFileName());
                        found = true;
                        break;
                    }
                }
            }

            if (!found) System.out.println("No entries contain that keyword.");
        } catch (IOException e) {
            System.out.println("Error searching entries.");
        }
    }

    private static void backupEntries() {
        String zipFileName = "diary_backup_" + LocalDateTime.now().format(FORMATTER) + ".zip";
        Path zipPath = Paths.get(zipFileName);

        try (ZipOutputStream zos = new ZipOutputStream(Files.newOutputStream(zipPath))) {
            for (Path entry : listEntries()) {
                zos.putNextEntry(new ZipEntry(entry.getFileName().toString()));
                Files.copy(entry, zos);
                zos.closeEntry();
            }
            System.out.println("Backup created: " + zipFileName);
        } catch (IOException e) {
            System.out.println("Failed to create backup.");
        }
    }

    private static List<Path> listEntries() throws IOException {
        if (!Files.exists(ENTRIES_DIR)) return Collections.emptyList();
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(ENTRIES_DIR, "*.txt")) {
            List<Path> list = new ArrayList<>();
            for (Path p : stream) list.add(p);
            return list;
        }
    }

    private static void loadConfig() {
        if (!Files.exists(CONFIG_FILE)) {
            config = new AppConfig();
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(CONFIG_FILE))) {
            config = (AppConfig) ois.readObject();
        } catch (Exception e) {
            config = new AppConfig();
        }
    }

    private static void saveConfig() {
        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(CONFIG_FILE))) {
            oos.writeObject(config);
        } catch (IOException e) {
            System.out.println("Warning: Could not save configuration.");
        }
    }
}
