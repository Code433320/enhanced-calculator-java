package com.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private Scanner scanner = new Scanner(System.in);
    private ContactDBHelper db = new ContactDBHelper();

    public static void main(String[] args) {
        new Main().run();
    }

    public void run() {
        while (true) {
            showMenu();
            int choice = getIntInput("Choose an option:");
            switch (choice) {
                case 1: addContact(); break;
                case 2: viewContacts(); break;
                case 3: updateContact(); break;
                case 4: deleteContact(); break;
                case 5:
                    System.out.println("Goodbye!");
                    return;
                default: System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void showMenu() {
        System.out.println("\n--- CONTACT MANAGEMENT ---");
        System.out.println("1. Add Contact");
        System.out.println("2. View Contacts");
        System.out.println("3. Update Contact");
        System.out.println("4. Delete Contact");
        System.out.println("5. Exit");
    }

    private void addContact() {
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Phone: ");
        String phone = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        db.addContact(new Contact(name, phone, email));
        System.out.println("✓ Contact added.");
    }

    private void viewContacts() {
        ArrayList<Contact> contacts = db.getAllContacts();
        if (contacts.isEmpty()) {
            System.out.println("No contacts.");
            return;
        }
        for (Contact c : contacts) System.out.println(c);
    }

    private void updateContact() {
        viewContacts();
        System.out.print("Enter contact ID to update: ");
        int id = getIntInput("");
        ArrayList<Contact> contacts = db.getAllContacts();
        Contact contactToUpdate = null;
        for (Contact c : contacts) {
            if (c.getId() == id) contactToUpdate = c;
        }
        if (contactToUpdate == null) {
            System.out.println("Invalid ID.");
            return;
        }
        System.out.print("New name (" + contactToUpdate.getName() + "): ");
        String name = scanner.nextLine().trim();
        System.out.print("New phone (" + contactToUpdate.getPhone() + "): ");
        String phone = scanner.nextLine().trim();
        System.out.print("New email (" + contactToUpdate.getEmail() + "): ");
        String email = scanner.nextLine().trim();
        if (!name.isEmpty()) contactToUpdate.setName(name);
        if (!phone.isEmpty()) contactToUpdate.setPhone(phone);
        if (!email.isEmpty()) contactToUpdate.setEmail(email);
        db.updateContact(contactToUpdate);
        System.out.println("✓ Contact updated.");
    }

    private void deleteContact() {
        viewContacts();
        System.out.print("Enter contact ID to delete: ");
        int id = getIntInput("");
        db.deleteContact(id);
        System.out.println("✓ Contact deleted.");
    }

    private int getIntInput(String prompt) {
        if (!prompt.isEmpty()) System.out.print(prompt + " ");
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Enter valid number: ");
        }
        int input = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return input;
    }
}
