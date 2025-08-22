package com.addressbook;
import com.addressbook.controller.ContactController;
import com.addressbook.view.ContactView;
import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        ContactView view = new ContactView();
        ContactController controller = new ContactController(view);
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n=== Address Book Menu ===");
            System.out.println("1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Search Contact");
            System.out.println("5. Sort Contacts");
            System.out.println("6. Show All Contacts");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); 
            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter phone: ");
                    String phone = scanner.nextLine();
                    System.out.print("Enter email: ");
                    String email = scanner.nextLine();
                    System.out.print("Enter address: ");
                    String address = scanner.nextLine();
                    controller.addContact(name, phone, email, address);
                    break;
                case 2:
                    System.out.print("Enter existing name: ");
                    String oldName = scanner.nextLine();
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter new phone: ");
                    String newPhone = scanner.nextLine();
                    System.out.print("Enter new email: ");
                    String newEmail = scanner.nextLine();
                    System.out.print("Enter new address: ");
                    String newAddress = scanner.nextLine();
                    controller.editContact(oldName, newName, newPhone, newEmail, newAddress);
                    break;
                case 3:
                    System.out.print("Enter name to delete: ");
                    String delName = scanner.nextLine();
                    controller.deleteContact(delName);
                    break;
                case 4:
                    System.out.print("Enter search keyword (name/phone/email): ");
                    String keyword = scanner.nextLine();
                    controller.searchContact(keyword);
                    break;
                case 5:
                    System.out.print("Sort by (name/phone/email): ");
                    String criteria = scanner.nextLine();
                    controller.sortContacts(criteria);
                    break;
                case 6:
                    controller.showAllContacts();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);
        scanner.close();
    }
}
