package contactmanager.view;

import java.util.Scanner;

public class ContactView {
    private Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        System.out.println("\n--- Contact Manager ---");
        System.out.println("1. Add Contact");
        System.out.println("2. View Contacts");
        System.out.println("3. Search Contact");
        System.out.println("4. Edit Contact");
        System.out.println("5. Delete Contact");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");
    }

    public String getInput(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}
