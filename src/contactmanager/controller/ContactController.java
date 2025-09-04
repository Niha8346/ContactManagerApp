package contactmanager.controller;

import contactmanager.model.Contact;
import contactmanager.view.ContactView;

import java.util.ArrayList;
import java.util.Iterator;

public class ContactController {
    private ArrayList<Contact> contactList = new ArrayList<>();
    private ContactView view = new ContactView();

    public void start() {
        while (true) {
            view.showMenu();
            String choice = view.getInput("");

            switch (choice) {
                case "1":
                    addContact();
                    break;
                case "2":
                    viewContacts();
                    break;
                case "3":
                    searchContact();
                    break;
                case "4":
                    editContact();
                    break;
                case "5":
                    deleteContact();
                    break;
                case "6":
                    view.showMessage("👋 Exiting Contact Manager.");
                    return;
                default:
                    view.showMessage("⚠️ Invalid choice.");
            }
        }
    }

    private void addContact() {
        String name = view.getInput("Enter Name: ");
        String phone = view.getInput("Enter Phone: ");
        String email = view.getInput("Enter Email: ");
        contactList.add(new Contact(name, phone, email));
        view.showMessage("✅ Contact added successfully.");
    }

    private void viewContacts() {
        if (contactList.isEmpty()) {
            view.showMessage("⚠️ No contacts to display.");
        } else {
            for (Contact c : contactList) {
                view.showMessage(c.toString());
            }
        }
    }

    private void searchContact() {
        String keyword = view.getInput("Enter name to search: ");
        boolean found = false;
        for (Contact c : contactList) {
            if (c.getName().equalsIgnoreCase(keyword)) {
                view.showMessage("🔍 Found: " + c);
                found = true;
            }
        }
        if (!found) {
            view.showMessage("❌ Contact not found.");
        }
    }

    private void editContact() {
        String keyword = view.getInput("Enter name to edit: ");
        for (Contact c : contactList) {
            if (c.getName().equalsIgnoreCase(keyword)) {
                String newPhone = view.getInput("Enter new phone: ");
                String newEmail = view.getInput("Enter new email: ");
                c.setPhone(newPhone);
                c.setEmail(newEmail);
                view.showMessage("✏️ Contact updated.");
                return;
            }
        }
        view.showMessage("❌ Contact not found.");
    }

    private void deleteContact() {
        String keyword = view.getInput("Enter name to delete: ");
        Iterator<Contact> iterator = contactList.iterator();
        while (iterator.hasNext()) {
            Contact c = iterator.next();
            if (c.getName().equalsIgnoreCase(keyword)) {
                iterator.remove();
                view.showMessage("🗑️ Contact deleted.");
                return;
            }
        }
        view.showMessage("❌ Contact not found.");
    }
}
