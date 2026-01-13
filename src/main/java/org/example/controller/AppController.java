package org.example.controller;
import org.example.model.*;
import org.example.repository.AppRepository;
import org.example.service.AppService;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class AppController {
    private final AppService service = new AppService();
    private final AppRepository repo = new AppRepository();
    private final Scanner scanner = new Scanner(System.in);

    private List<Driver> drivers;
    private List<Penalty> penalties;
    private List<Event> events;

    public void start() {
        try {
            // Task 1: Incarcare si Afisare Statistici Initiale [cite: 227]
            loadData();
            printInitialStats();

            // Task 2: Filtrare
            System.out.println("\n--- Task 2: Filtrare ---");
            System.out.print("Input team: ");
            String t= scanner.nextLine();
            service.filterActiveDrivers(drivers,t).forEach(System.out::println);

            // Task 3: Sortare
            System.out.println("\n--- Task 3: Sortare ---");
            List<Driver> sorted = service.sortDrivers(drivers);
            sorted.forEach(System.out::println);

            // Task 4: Scriere in fisier
            repo.writeDriversToFile("drivers_sorted.txt", sorted);
            System.out.println("\n--- Task 4: Salvat in tributes_sorted.txt ---");
        }
     catch (Exception e) {
        System.out.println("Eroare: " + e.getMessage());
        e.printStackTrace();
    }
    }
    private void loadData() throws IOException {
        drivers = repo.readDrivers("drivers.json");
        events = repo.readEvents("events.json");
        penalties = repo.readPenalties("penalties.json");
    }

    private void printInitialStats() {
        System.out.println("Drivers loaded: " + drivers.size());
        System.out.println("Events loaded: " + events.size());
        System.out.println("Peanlties loaded: " + penalties.size());

        System.out.println("\n--- All  Drivers ---");
        drivers.forEach(System.out::println);
    }
}