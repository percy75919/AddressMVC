package com.addressbook.controller;
import com.addressbook.model.Contact;
import com.addressbook.view.ContactView;
import java.util.*;
public class ContactController {
    private List<Contact> contacts;
    private ContactView view;
    public ContactController(ContactView view) {
        this.contacts = new ArrayList<>();
        this.view = view;
    }
    public void addContact(String name, String phone, String email, String address) {
        Contact contact = new Contact(name, phone, email, address);
        contacts.add(contact);
        view.showMessage("Contact added successfully!");
    }
    public void editContact(String oldName, String newName, String newPhone, String newEmail, String newAddress) {
        for (Contact c : contacts) {
            if (c.getName().equalsIgnoreCase(oldName)) {
                c.setName(newName);
                c.setPhone(newPhone);
                c.setEmail(newEmail);
                c.setAddress(newAddress);
                view.showMessage("Contact updated successfully!");
                return;
            }
        }
        view.showMessage("Contact not found!");
    }
    public void deleteContact(String name) {
        Iterator<Contact> iterator = contacts.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getName().equalsIgnoreCase(name)) {
                iterator.remove();
                view.showMessage("Contact deleted successfully!");
                return;
            }
        }
        view.showMessage("Contact not found!");
    }
    public void searchContact(String keyword) {
        List<Contact> results = new ArrayList<>();
        for (Contact c : contacts) {
            if (c.getName().equalsIgnoreCase(keyword) ||
                c.getPhone().equalsIgnoreCase(keyword) ||
                c.getEmail().equalsIgnoreCase(keyword)) {
                results.add(c);
            }
        }
        if (results.isEmpty()) {
            view.showMessage("No contact found.");
        } else {
            view.displayAllContacts(results);
        }
    }
    public void sortContacts(String criteria) {
        switch (criteria.toLowerCase()) {
            case "name":
                contacts.sort(Comparator.comparing(Contact::getName));
                break;
            case "phone":
                contacts.sort(Comparator.comparing(Contact::getPhone));
                break;
            case "email":
                contacts.sort(Comparator.comparing(Contact::getEmail));
                break;
            default:
                view.showMessage("Invalid sort criteria!");
                return;
        }
        view.showMessage("Contacts sorted by " + criteria + ":");
        view.displayAllContacts(contacts);
    }
    public void showAllContacts() {
        view.displayAllContacts(contacts);
    }
}
