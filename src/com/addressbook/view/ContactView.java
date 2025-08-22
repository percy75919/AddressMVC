package com.addressbook.view;

import com.addressbook.model.Contact;
import java.util.List;

public class ContactView {
    public void showMessage(String message) {
        System.out.println(message);
    }

    public void displayAllContacts(List<Contact> contacts) {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
        } else {
            for (Contact c : contacts) {
                System.out.println(c);
            }
        }
    }
}
