package edu.bbte.softeng.dhim2228;

import edu.bbte.softeng.dhim2228.model.Invoice;
import edu.bbte.softeng.dhim2228.repository.inmemory.InmemoryInvoice;
import lombok.extern.slf4j.Slf4j;

import java.util.Scanner;

@Slf4j
public class Main {
    private static final InmemoryInvoice invoiceDAO = new InmemoryInvoice();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nValassz egy muveletet:");
            System.out.println("1. Uj szamla letrehozasa");
            System.out.println("2. Szamlak megjelenitese");
            System.out.println("3. Szamla frissitese");
            System.out.println("4. Szamla torlese");
            System.out.println("5. Kilepes");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> createInvoice();
                case 2 -> displayInvoices();
                case 3 -> updateInvoice();
                case 4 -> deleteInvoice();
                case 5 -> {
                    System.out.println("Kilepes...");
                    return;
                }
                default -> System.out.println("Ervenytelen valasztas. Probald ujra.");
            }
        }
    }

    private static void createInvoice() {
        log.info("Create invoice...");
        System.out.print("Add meg az összeget: ");
        double amount = scanner.nextDouble();

        System.out.print("Add meg az adot: ");
        double tax = scanner.nextDouble();
        scanner.nextLine();

        Invoice invoice = new Invoice(amount, tax);
        invoiceDAO.create(invoice);

        System.out.println("Számla létrehozva: " + invoice);
    }

    private static void displayInvoices() {
        log.info("Display invoices...");
        System.out.println("Számlák listája:");
        for (Invoice invoice : invoiceDAO.getAllInvoices()) {
            System.out.println(invoice);
        }
    }

    private static void updateInvoice() {
        log.info("Update invoice...");
        System.out.print("Add meg a frissitendo szamla ID-jat: ");
        final long id = scanner.nextLong();

        System.out.print("Add meg az új osszeget: ");
        final double newAmount = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Add meg az új adot: ");
        double newTax = scanner.nextDouble();
        scanner.nextLine();

        Invoice invoice = new Invoice(newAmount, newTax);
        invoiceDAO.update(id, invoice);

        System.out.println("Szamla frissitve: " + invoice);
    }

    private static void deleteInvoice() {
        log.info("Delete invoice...");
        System.out.print("Add meg a torlendo szamla ID-jat: ");
        long id = scanner.nextLong();

        invoiceDAO.delete(id);
        System.out.println("Számla torolve");
    }
}
