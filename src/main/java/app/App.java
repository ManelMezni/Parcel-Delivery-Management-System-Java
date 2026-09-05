package app;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import entites.Client;
import entites.Destination;
import entites.Fabrique;
import entites.Paquet;

/**
 * Simple text-menu front-end for the Parcel Delivery Management System.
 * Lets you register destinations and clients, create parcels through the
 * Fabrique factory (which auto-picks "Leger"/"Lourd" based on weight), and
 * see the computed delivery price for each one.
 */
public class App {

    private static final Scanner sc = new Scanner(System.in);
    private static final List<Destination> destinations = new ArrayList<>();
    private static final List<Client> clients = new ArrayList<>();
    private static final List<Paquet> parcels = new ArrayList<>();
    private static final Fabrique fabrique = new Fabrique();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n=== Parcel Delivery Management ===");
            System.out.println("1) Add a destination");
            System.out.println("2) Add a client");
            System.out.println("3) Create a parcel");
            System.out.println("4) List all parcels and prices");
            System.out.println("0) Quit");
            System.out.print("> ");
            switch (sc.nextLine().trim()) {
                case "1" -> addDestination();
                case "2" -> addClient();
                case "3" -> createParcel();
                case "4" -> listParcels();
                case "0" -> running = false;
                default -> System.out.println("Not a valid option.");
            }
        }
        System.out.println("Bye!");
    }

    private static void addDestination() {
        System.out.print("Destination name: ");
        String nom = sc.nextLine().trim();
        float forfait = readFloat("Flat rate (tarif forfait) for light parcels: ");
        float parKg = readFloat("Rate per kg (tarif kg) for heavy parcels: ");
        destinations.add(new Destination(nom, forfait, parKg));
        System.out.println("Added destination '" + nom + "'.");
    }

    private static void addClient() {
        System.out.print("Client name: ");
        String nom = sc.nextLine().trim();
        System.out.print("Client phone: ");
        String tel = sc.nextLine().trim();
        clients.add(new Client().setNom(nom).setTel(tel));
        System.out.println("Added client '" + nom + "'.");
    }

    private static void createParcel() {
        if (destinations.isEmpty() || clients.isEmpty()) {
            System.out.println("Add at least one destination and one client first.");
            return;
        }
        listDestinations();
        int d = readInt("Destination number: ");
        listClients();
        int c = readInt("Client number: ");
        float poids = readFloat("Weight in kg (>2kg becomes a 'Lourd' parcel): ");
        System.out.print("Delivery address: ");
        String adresse = sc.nextLine().trim();
        System.out.print("Nature of contents (only used for heavy parcels): ");
        String nature = sc.nextLine().trim();
        float valeur = readFloat("Declared value (only used for heavy parcels): ");
        boolean accuse = readYesNo("Include delivery confirmation (accuse de reception)? (y/n): ");

        Paquet p = fabrique.creerPaquet(poids, destinations.get(d - 1), adresse,
                clients.get(c - 1), nature, valeur, accuse);
        parcels.add(p);
        System.out.printf("Created parcel: %s -> price: %.2f%n", p, p.getMontant());
    }

    private static void listParcels() {
        if (parcels.isEmpty()) {
            System.out.println("No parcels yet.");
            return;
        }
        for (int i = 0; i < parcels.size(); i++) {
            Paquet p = parcels.get(i);
            System.out.printf("%d) %s -> price: %.2f%n", i + 1, p, p.getMontant());
        }
    }

    private static void listDestinations() {
        System.out.println("Destinations:");
        for (int i = 0; i < destinations.size(); i++) {
            System.out.println("  " + (i + 1) + ") " + destinations.get(i));
        }
    }

    private static void listClients() {
        System.out.println("Clients:");
        for (int i = 0; i < clients.size(); i++) {
            System.out.println("  " + (i + 1) + ") " + clients.get(i));
        }
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(sc.nextLine().trim());
    }

    private static float readFloat(String prompt) {
        System.out.print(prompt);
        return Float.parseFloat(sc.nextLine().trim());
    }

    private static boolean readYesNo(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim().equalsIgnoreCase("y");
    }
}
