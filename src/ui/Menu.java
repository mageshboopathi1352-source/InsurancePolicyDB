package src.ui;

import src.database.PolicyDatabase;
import src.model.*;
import src.util.FileHandler;

import java.util.Scanner;

public class Menu {
    private PolicyDatabase db = new PolicyDatabase();
    private Scanner sc = new Scanner(System.in);

    public void start() {
        try {
            db.getPolicies().addAll(FileHandler.load());
        } catch (Exception e) {}

        while (true) {
            System.out.println("\n1. Add Policy\n2. View\n3. Search\n4. Save & Exit");
            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> addPolicy();
                case 2 -> db.viewPolicies();
                case 3 -> searchPolicy();
                case 4 -> {
                    try {
                        FileHandler.save(db.getPolicies());
                    } catch (Exception e) {}
                    System.out.println("Saved. Exiting...");
                    return;
                }
            }
        }
    }

    private void addPolicy() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Type (HEALTH/LIFE/VEHICLE): ");
        PolicyType type = PolicyType.valueOf(sc.next().toUpperCase());

        System.out.print("Premium: ");
        double premium = sc.nextDouble();

        db.addPolicy(new Policy(id, name, type, premium));
    }

    private void searchPolicy() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        var p = db.searchPolicy(id);
        System.out.println(p != null ? p : "Not Found");
    }
}