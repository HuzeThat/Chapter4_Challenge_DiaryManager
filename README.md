

# Chapter 4 Challenge: Personal Diary Manager

## Project Name: `Chapter4_Challenge_DiaryManager`

Welcome to the **Personal Diary Manager**, a command-line Java application designed to help users write, read, search, and back up diary entries. This project demonstrates mastery of Java I/O, file management using `java.nio.file`, serialization, and ZIP file handling.

---

## ✨ Overview

This application provides a simple and intuitive menu system to create and manage diary entries. Each diary entry is saved as a timestamped text file, ensuring uniqueness and chronological organization.

The system also supports searching through entries for specific keywords, serialization for saving application state, and a backup feature that compresses all entries into a ZIP file.

---

## 📁 Project Structure

```
DiaryManager/
├── entries/                    # Directory where diary entries are saved
│   ├── diary_2023_10_25_14_30_45.txt
│   ├── diary_2023_10_26_09_15_22.txt
│   └── diary_2023_10_27_19_45_10.txt
├── diary_config.ser            # Serialized configuration file
└── DiaryManager.java           # Main application source code
```

---

## 📝 Features

### 1. **Entry Management**

* Each diary entry is saved as a separate `.txt` file.
* Filenames include timestamps (e.g., `diary_2025_01_14_16_22_10.txt`).
* Timestamp format uses `LocalDateTime` and `DateTimeFormatter`.

### 2. **Write Mode**

* The user types diary content.
* Typing `END` on a new line finishes the entry.
* Entry is automatically saved to the `entries/` directory.

### 3. **Read Mode**

* Displays a numbered list of existing diary entries.
* User selects an entry to view its contents.

### 4. **Search Mode**

* User can search entries by keyword.
* Displays which entries contain the keyword.

### 5. **Backup Mode**

* Creates a ZIP file backup of all diary entries.
* ZIP file is timestamped.

### 6. **Serialization (Bonus Feature)**

* Saves app state (e.g., how many times the app was opened).
* Uses an `AppConfig` class serialized into `diary_config.ser`.

---

## 🧰 Technical Details

### **Java Concepts Used**

* `BufferedReader`, `BufferedWriter` for text I/O
* `Files` API (`java.nio.file`)
* `LocalDateTime`, `DateTimeFormatter`
* DirectoryStream for listing files
* Exception handling for robust file operations
* ZIP compression with `ZipOutputStream`
* Object serialization (`ObjectInputStream`, `ObjectOutputStream`)

---

## ▶️ How to Run the Application

1. Ensure Java 8 or higher is installed.
2. Compile the source code:

   ```bash
   javac DiaryManager.java
   ```
3. Run the application:

   ```bash
   java DiaryManager
   ```
4. The `entries/` folder will be automatically created if missing.

---

## 📋 Menu Options

When you run the program, you’ll see:

```
=== PERSONAL DIARY MANAGER ===
1. Write Entry
2. Read Entry
3. Search Entries
4. Backup Diary (ZIP)
5. Exit
```

Follow the prompts to interact with the diary manager.

---

## 🔒 Error Handling

* All file operations are wrapped with try/catch blocks.
* If a directory or file is missing or inaccessible, the application responds gracefully.
* Invalid menu inputs are handled with user-friendly messages.

---

## 🎁 Bonus Features Included

* **State Serialization:** Saves app usage statistics.
* **ZIP Backups:** Archive all diary entries into a timestamped ZIP.

---

## 🚀 Future Enhancements (Optional Ideas)

* Password protection for entries
* GUI interface using JavaFX
* Tagging system for diary entries
* Automatic cloud backup

---