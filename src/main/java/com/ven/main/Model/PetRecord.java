package com.ven.main.Model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class PetRecord {

    private LocalDate date;
    private LocalTime time;
    private List<String> allHistoryContainer = new ArrayList<>();
    private List<String> specificHistoryContainer = new ArrayList<>();

    private String petId;
    private String petType;
    private String specificHistoryFile;
    private String allHistoryFile = "src/main/resources/allHistory.txt";
    private File historyFile;

    // for new records
    public PetRecord(Pet pet) {
        this.petId = generateId();
        this.petType = pet.getClass().getSimpleName();

        this.specificHistoryFile = "src/main/resources/specifichistory/" + this.petId + ".txt";
        this.historyFile = new File(specificHistoryFile);
    }

    // for searching purposes
    public PetRecord(String petId, Pet pet) {
        this.petId = petId;
        this.petType = pet.getClass().getSimpleName();

        this.specificHistoryFile = "src/main/resources/specifichistory/" + petId + ".txt";
        this.historyFile = new File(specificHistoryFile);
    }

    public PetRecord(String petId) {
        this.petId = petId;

        this.specificHistoryFile = "src/main/resources/specifichistory/" + this.petId + ".txt";
        this.historyFile = new File(this.specificHistoryFile);
    }

    public void saveRecord(Pet petInfo, String reason) {
        this.allHistoryContainer = loadHistory(this.allHistoryFile);
        date = LocalDate.now();
        time = LocalTime.now();

        boolean isSaving = true;

        while (isSaving) {
            try (BufferedWriter specificHistoryWriter =
                            new BufferedWriter(new FileWriter(this.specificHistoryFile, true));
                    BufferedWriter allHistoryWriter =
                            new BufferedWriter(new FileWriter(this.allHistoryFile, true)); ) {

                allHistoryWriter.write(
                        (allHistoryContainer.size() + 1)
                                + ","
                                + this.petType
                                + ","
                                + petInfo.getPetName()
                                + ","
                                + petInfo.getPetAge()
                                + ","
                                + date
                                + ","
                                + time
                                + ","
                                + reason);
                allHistoryWriter.newLine();

                specificHistoryWriter.write(
                        this.petId
                                + ","
                                + this.petType
                                + ","
                                + petInfo.getPetName()
                                + ","
                                + petInfo.getPetAge()
                                + ","
                                + date
                                + ","
                                + time
                                + ","
                                + reason);
                specificHistoryWriter.newLine();

                this.allHistoryContainer = loadHistory(this.allHistoryFile);

                System.out.println("\nRecord has been saved.\n");
                isSaving = false;
            } catch (FileNotFoundException e) {
                System.out.println("\nCreating a file history...");
                if (!ensureFileExists(historyFile)) {
                    System.out.println(
                            "\nError: Something happened in creating the file history.\n");
                }
            } catch (IOException e) {
                System.err.println(
                        "\nError: An issue occurred while reading the file.\nStopped saving...\n");
                isSaving = false;
            }
        }
    }

    public void specificPetHistory() {
        this.specificHistoryContainer = loadHistory(this.specificHistoryFile);

        System.out.println("\n=== YOUR PET HISTORY RECORD ===\n");
        if (specificHistoryContainer.isEmpty()) {
            System.out.println("Record is empty.");
        } else {
            int counter = 1;
            for (String record : specificHistoryContainer) {
                System.out.printf("[%d] %s%n", counter, record);
                counter++;
            }
        }
        System.out.println();
    }

    public boolean confirmOldClient() {
        if (historyFile.exists()) {
            return true;
        }

        return false;
    }

    private boolean ensureFileExists(File specificHistoryFile) {
        try {
            specificHistoryFile.createNewFile();
            return true;
        } catch (IOException e) {
            System.err.println("Failed to create file.");
            return false;
        }
    }

    private ArrayList<String> loadHistory(String fileName) {
        ArrayList<String> tempHistoryList = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] values = line.trim().split(",");

                if (values.length == 7) {
                    tempHistoryList.add(
                            values[0] + "," + values[1] + "," + values[2] + "," + values[3] + ","
                                    + values[4] + "," + values[5] + "," + values[6]);
                }
            }
        } catch (FileNotFoundException e) {
            // silent catcher
        } catch (IOException e) {
            System.out.println(
                    "Error: An issue occurred while reading the file.\nStopped saving...");
        }

        return tempHistoryList;
    }

    private static String generateId() {
        File file = new File("src/main/resources/allHistory.txt");
        if (!file.exists()) return "1";
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            int count = 0;
            while (reader.readLine() != null) count++;
            return String.valueOf(count + 1);
        } catch (IOException e) {
            return "1";
        }
    }
}
