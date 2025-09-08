/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mycycletracker;



/**
 *
 * @author RC_Student_lab
 */
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class MyCycleTracker {
    static Scanner scanner = new Scanner(System.in);
    static String name;
    static int age;
    static int cycleLength;
    static LocalDate lastPeriodDate;
    static String symptom;
    static final String FILE_NAME = "cycle_data.txt";
    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        loadData(); // Load saved data if available
        while (true) {
            System.out.println("\n===== MyCycle Tracker =====");
            System.out.println("1. Enter Period Info");
            System.out.println("2. View Prediction");
            System.out.println("3. Log Symptoms");
            System.out.println("4. View All Data");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    enterPeriodInfo();
                    break;
                case "2":
                    viewPrediction();
                    break;
                case "3":
                    logSymptoms();
                    break;
                case "4":
                    viewAllData();
                    break;
                case "5":
                    saveData();
                    System.out.println("Data saved. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    static void enterPeriodInfo() {
        System.out.print("Enter your name: ");
        name = scanner.nextLine();
        System.out.print("Enter your age: ");
        age = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter your average cycle length (days): ");
        cycleLength = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter the first day of your last period (yyyy-MM-dd): ");
        lastPeriodDate = LocalDate.parse(scanner.nextLine(), formatter);
        System.out.println("Period info saved.");
    }

    static void viewPrediction() {
        if (lastPeriodDate == null || cycleLength == 0) {
            System.out.println("Please enter your period info first.");
            return;
        }
        LocalDate nextPeriodDate = lastPeriodDate.plusDays(cycleLength);
        LocalDate fertileStart = nextPeriodDate.plusDays(31);
        LocalDate fertileEnd = fertileStart.plusDays(3);

        System.out.println("\nPrediction for " + name + ":");
        System.out.println("Next Period Start: " + nextPeriodDate.format(formatter));
        System.out.println("Fertile Window: " + fertileStart.format(formatter) + " to " + fertileEnd.format(formatter));
    }

    static void logSymptoms() {
        System.out.print("Enter your symptoms (e.g., cramps, mood swings, headache): ");
        symptom = scanner.nextLine();
        System.out.println("Symptoms logged.");
    }

    static void viewAllData() {
        System.out.println("\n===== Stored Data =====");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        if (lastPeriodDate != null) {
            System.out.println("Last Period Date: " + lastPeriodDate.format(formatter));
            System.out.println("Cycle Length: " + cycleLength + " days");
        }
        System.out.println("Symptoms: " + (symptom != null ? symptom : "No symptoms logged yet."));
    }

    static void saveData() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            writer.write(name + "\n");
            writer.write(age + "\n");
            writer.write(cycleLength + "\n");
            writer.write((lastPeriodDate != null ? lastPeriodDate.format(formatter) : "") + "\n");
            writer.write((symptom != null ? symptom : "") + "\n");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    static void loadData() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return; // No saved data yet
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            name = reader.readLine();
            age = Integer.parseInt(reader.readLine());
            cycleLength = Integer.parseInt(reader.readLine());
            String dateStr = reader.readLine();
            if (!dateStr.isEmpty()) {
                lastPeriodDate = LocalDate.parse(dateStr, formatter);
            }
            symptom = reader.readLine();
            System.out.println("Data loaded for " + name + ".");
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}
