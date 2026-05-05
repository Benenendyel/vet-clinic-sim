package com.ven.main.Service;

import com.ven.main.Exception.*;
import com.ven.main.Model.*;

import java.util.Scanner;

public class VeterinaryClinic {

    private Scanner scanner = new Scanner(System.in);

    public void run() {
        boolean isCheckedIn = true;
        while (isCheckedIn) {
            try {
                clearScreen();

                System.out.println("=== VETERINARIAN ===");
                System.out.println("1. New Client");
                System.out.println("2. Old Client");
                System.out.println("3. Exit Program");

                System.out.print("\nChoose option: ");
                String clientOption = scanner.nextLine();

                if (clientOption.length() == 0) {
                    throw new EmptyInputException(
                            "\nError: Empty input. Please do not leave an empty input.\n");
                }

                if (clientOption.length() > 1) {
                    throw new InvalidInputLengthException(
                            "\nError: Invalid Input Length. Only enter one digit.\n");
                }

                if (!Character.isDigit(clientOption.charAt(0))) {
                    throw new InvalidInputException(
                            "\nError: Invalid input. Please choose on available option\n");
                }

                clearScreen();
                switch (Integer.parseInt(clientOption)) {
                    case 1 -> handleNewClient();
                    case 2 -> handleOldClient();
                    case 3 -> {
                        System.out.println("You exited the program.");
                        isCheckedIn = false;
                    }
                    default ->
                            throw new OptionUnavailableException(
                                    "\n"
                                        + "Error: Option not available. Please choose one avaiable"
                                        + " option.\n");
                }
            } catch (OptionUnavailableException e) {
                System.out.println(e.getMessage());
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            } catch (InvalidInputLengthException e) {
                System.out.println(e.getMessage());
            } catch (EmptyInputException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void handleNewClient() {
        clearScreen();
        boolean isAsking = true;

        while (isAsking) {
            try {
                clearScreen();

                System.out.println("=== NEW CLIENT HANDLING ===");
                System.out.println("1. Add record");
                System.out.println("2. Back");

                System.out.print("\nChoose option: ");
                String clientOption = scanner.nextLine();

                if (clientOption.length() == 0) {
                    throw new EmptyInputException(
                            "\nError: Empty input. Please do not leave an empty input.\n");
                }

                if (clientOption.length() > 1) {
                    throw new InvalidInputLengthException(
                            "\nError: Invalid Input Length. Only enter one digit.\n");
                }

                if (!Character.isDigit(clientOption.charAt(0))) {
                    throw new InvalidInputException(
                            "\nError: Invalid input. Please choose on available option\n");
                }

                switch (Integer.parseInt(clientOption)) {
                    case 1 -> {
                        String[] infos = {"Pet Name", "Pet Age", "Reason Visit"};
                        String[] petInfos = new String[3];
                        int counter = 0;

                        System.out.println("=== YOU ARE ADDING A RECORD ===");
                        while (counter < infos.length) {
                            try {
                                System.out.printf("%s: ", infos[counter]);
                                String inputInfo = scanner.nextLine();

                                if (counter == 0) {
                                    for (int i = 0; i < inputInfo.length(); i++) {
                                        if (Character.isDigit(inputInfo.charAt(i))) {
                                            throw new InvalidInputException(
                                                    "\n"
                                                            + "Error: Input valid. No numeric"
                                                            + " characters allowed.\n");
                                        }
                                    }
                                }

                                if (counter == 1) {
                                    for (int i = 0; i < inputInfo.length(); i++) {
                                        if (!Character.isDigit(inputInfo.charAt(i))) {
                                            throw new InvalidInputException(
                                                    "\n"
                                                            + "Error: Input valid. No alphabetical"
                                                            + " characters allowed.\n");
                                        }
                                    }
                                }

                                petInfos[counter] = inputInfo;
                                counter++;
                            } catch (InvalidInputException e) {
                                System.out.println(e.getMessage());
                            }
                        }

                        boolean isChoosingPet = true;
                        while (isChoosingPet) {
                            try {
                                Pet petType;
                                System.out.println("Choose your pet type: ");
                                System.out.println("1. Dog");
                                System.out.println("2. Cat");

                                System.out.print("\nChoose Option: ");
                                String petTypeOption = scanner.nextLine().toLowerCase();

                                if (petTypeOption.length() == 0) {
                                    throw new EmptyInputException(
                                            "\n"
                                                + "Error: Empty input. Please do not leave an empty"
                                                + " input field.\n");
                                }

                                if (petTypeOption.length() > 1) {
                                    throw new InvalidInputLengthException(
                                            "\n"
                                                    + "Error: Input valid. No numeric"
                                                    + " characters allowed.\n");
                                }

                                if (!Character.isDigit(petTypeOption.charAt(0))) {
                                    throw new InvalidInputException(
                                            "\n"
                                                + "Error: Invalid input. Please choose on available"
                                                + " option\n");
                                }

                                switch (Integer.parseInt(petTypeOption)) {
                                    case 1 -> {
                                        System.out.print("Breed: ");
                                        String dogBreed = scanner.nextLine();

                                        petType =
                                                new Dog(
                                                        petInfos[0],
                                                        Integer.parseInt(petInfos[1]),
                                                        dogBreed);
                                    }
                                    case 2 -> {
                                        System.out.print("Amount of Lives: ");
                                        String amountOfLives = scanner.nextLine();

                                        petType =
                                                new Cat(
                                                        petInfos[0],
                                                        Integer.parseInt(petInfos[1]),
                                                        Integer.parseInt(amountOfLives));
                                    }
                                    default -> {
                                        throw new OptionUnavailableException(
                                                "\n"
                                                        + "Error: Invalid option. Please choose one"
                                                        + " available option.\n");
                                    }
                                }

                                PetRecord record = new PetRecord(petType);
                                record.saveRecord(petType, petInfos[2]);
                                isChoosingPet = false;
                            } catch (OptionUnavailableException e) {
                                System.out.println(e.getMessage());
                            } catch (InvalidInputException e) {
                                System.out.println(e.getMessage());
                            } catch (InvalidInputLengthException e) {
                                System.out.println(e.getMessage());
                            } catch (EmptyInputException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                    }
                    case 2 -> {
                        System.out.println("You backed to the menu.");
                        clearScreen();
                        isAsking = false;
                    }
                    default ->
                            throw new OptionUnavailableException(
                                    "\n"
                                        + "Error: Option not available. Please choose one avaiable"
                                        + " option.\n");
                }
            } catch (OptionUnavailableException e) {
                System.out.println(e.getMessage());
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            } catch (InvalidInputLengthException e) {
                System.out.println(e.getMessage());
            } catch (EmptyInputException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void handleOldClient() {
        clearScreen();
        boolean isAsking = true;

        while (isAsking) {
            try {
                System.out.println("=== OLD CLIENT HANDLING ===");
                System.out.println("1. Add new record");
                System.out.println("2. Search record");
                System.out.println("3. Back");

                System.out.print("\nChoose option: ");
                String clientOption = scanner.nextLine();

                if (clientOption.length() == 0) {
                    throw new EmptyInputException(
                            "\n"
                                    + "Error: Empty input. Please do not leave an empty"
                                    + " field.\n");
                }

                if (clientOption.length() > 1) {
                    throw new InvalidInputLengthException(
                            "\nError: Invalid Input Length. Only enter one digit.\n");
                }

                if (!Character.isDigit(clientOption.charAt(0))) {
                    throw new InvalidInputException(
                            "\nError: Invalid input. Please choose on available option\n");
                }

                switch (Integer.parseInt(clientOption)) {
                    case 1 -> {
                        boolean isAddingRecord = true;

                        while (isAddingRecord) {
                            try {
                                System.out.print("Enter ID: ");
                                String petId = scanner.nextLine();

                                if (petId.length() == 0) {
                                    throw new EmptyInputException(
                                            "\n"
                                                + "Error: Empty input. Please do not leave an empty"
                                                + " field.\n");
                                }

                                for (int i = 0; i < petId.length(); i++) {
                                    if (!Character.isDigit(petId.charAt(i))) {
                                        throw new InvalidInputException(
                                                "\n"
                                                        + "Error: Invalid input. Please choose on"
                                                        + " available option\n");
                                    }
                                }

                                if (new PetRecord(petId).confirmOldClient()) {
                                    String[] infos = {"Pet Name", "Pet Age", "Reason Visit"};
                                    String[] petInfos = new String[3];
                                    int counter = 0;

                                    System.out.println("=== YOU ARE ADDING NEW RECORD ===");
                                    while (counter < infos.length) {
                                        try {
                                            System.out.printf("%s: ", infos[counter]);
                                            String inputInfo = scanner.nextLine();

                                            if (inputInfo.length() == 0) {
                                                throw new EmptyInputException(
                                                        "\n"
                                                            + "Error: Empty input. Please do not"
                                                            + " leave an empty field.");
                                            }

                                            if (counter == 0) {
                                                for (int i = 0; i < inputInfo.length(); i++) {
                                                    if (Character.isDigit(inputInfo.charAt(i))) {
                                                        throw new InvalidInputException(
                                                                "\n"
                                                                        + "Error: Input valid. No"
                                                                        + " numeric characters"
                                                                        + " allowed.\n");
                                                    }
                                                }
                                            }

                                            if (counter == 1) {
                                                for (int i = 0; i < inputInfo.length(); i++) {
                                                    if (!Character.isDigit(inputInfo.charAt(i))) {
                                                        throw new InvalidInputException(
                                                                "\n"
                                                                        + "Error: Input valid. No"
                                                                        + " alphabetical characters"
                                                                        + " allowed.\n");
                                                    }
                                                }
                                            }

                                            petInfos[counter] = inputInfo;
                                            counter++;
                                        } catch (InvalidInputException e) {
                                            System.out.println(e.getMessage());
                                        } catch (EmptyInputException e) {
                                            System.out.println(e.getMessage());
                                        }
                                    }

                                    Pet petType;
                                    while (true) {
                                        try {
                                            System.out.println("Choose your pet type: ");
                                            System.out.println("1. Dog");
                                            System.out.println("2. Cat");

                                            System.out.print("\nChoose Option: ");
                                            String petTypeOption = scanner.nextLine().toLowerCase();

                                            if (petTypeOption.length() == 0) {
                                                throw new EmptyInputException(
                                                        "\n"
                                                            + "Error: Empty input. Please do not"
                                                            + " leave an empty field.\n");
                                            }

                                            if (petTypeOption.length() > 1) {
                                                throw new InvalidInputLengthException(
                                                        "\n"
                                                                + "Error: Input valid. No numeric"
                                                                + " characters allowed.\n");
                                            }

                                            if (!Character.isDigit(petTypeOption.charAt(0))) {
                                                throw new InvalidInputException(
                                                        "\n"
                                                            + "Error: Invalid input. Please choose"
                                                            + " on available option\n");
                                            }

                                            switch (Integer.parseInt(petTypeOption)) {
                                                case 1 -> {
                                                    System.out.print("Breed: ");
                                                    String dogBreed = scanner.nextLine();

                                                    petType =
                                                            new Dog(
                                                                    petInfos[0],
                                                                    Integer.parseInt(petInfos[1]),
                                                                    dogBreed);
                                                }
                                                case 2 -> {
                                                    System.out.print("Amount of Lives: ");
                                                    String amountOfLives = scanner.nextLine();

                                                    petType =
                                                            new Cat(
                                                                    petInfos[0],
                                                                    Integer.parseInt(petInfos[1]),
                                                                    Integer.parseInt(
                                                                            amountOfLives));
                                                }
                                                default ->
                                                        throw new OptionUnavailableException(
                                                                "\n"
                                                                    + "Error: Invalid option."
                                                                    + " Please choose one available"
                                                                    + " option.\n");
                                            }

                                            PetRecord record = new PetRecord(petId, petType);
                                            record.saveRecord(petType, petInfos[2]);
                                            isAddingRecord = false;
                                            break;
                                        } catch (OptionUnavailableException e) {
                                            System.out.println(e.getMessage());
                                        } catch (InvalidInputException e) {
                                            System.out.println(e.getMessage());
                                        } catch (InvalidInputLengthException e) {
                                            System.out.println(e.getMessage());
                                        } catch (EmptyInputException e) {
                                            System.out.println(e.getMessage());
                                        }
                                    }

                                } else {
                                    throw new NewClientException(
                                            "\n"
                                                + "Error: Record Non Existent. Please proceed to"
                                                + " main menu and choose new client.\n");
                                }
                            } catch (NewClientException e) {
                                System.out.println(e.getMessage());
                                isAddingRecord = false;
                            } catch (InvalidInputException e) {
                                System.out.println(e.getMessage());
                            } catch (EmptyInputException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                    }
                    case 2 -> {
                        while (true) {
                            try {
                                System.out.print("Enter id: ");
                                String petId = scanner.nextLine();

                                if (petId.length() == 0) {
                                    throw new EmptyInputException(
                                            "\n"
                                                    + "Error: Empty input. Please do not"
                                                    + " leave an empty field.\n");
                                }

                                for (int i = 0; i < petId.length(); i++) {
                                    if (!Character.isDigit(petId.charAt(i))) {
                                        throw new InvalidInputException(
                                                "\nError: Input valid. No"
                                                        + " alphabetical characters"
                                                        + " allowed.\n");
                                    }
                                }

                                if (new PetRecord(petId).confirmOldClient()) {
                                    new PetRecord(petId).specificPetHistory();
                                } else {
                                    throw new NewClientException(
                                            "\nError: Record Non Existent. Please proceed to"
                                                    + " main menu and choose new client.\n");
                                }
                            } catch (InvalidInputException e) {
                                System.out.println(e.getMessage());
                                continue;
                            } catch (NewClientException e) {
                                System.out.println(e.getMessage());
                            } catch (EmptyInputException e) {
                                System.out.println(e.getMessage());
                                continue;
                            }

                            break;
                        }
                    }
                    case 3 -> {
                        System.out.println("You backed to the menu.");
                        clearScreen();
                        isAsking = false;
                    }
                    default ->
                            throw new OptionUnavailableException(
                                    "\n"
                                        + "Error: Option not available. Please choose one avaiable"
                                        + " option.\n");
                }
            } catch (OptionUnavailableException e) {
                System.out.println(e.getMessage());
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            } catch (InvalidInputLengthException e) {
                System.out.println(e.getMessage());
            } catch (EmptyInputException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
