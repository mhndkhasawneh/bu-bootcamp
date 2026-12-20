import java.util.*;

public class ContactManager {

    public static void main(String[] args) {

        HashMap<String, Contact> contacts = new HashMap<>();

        // Step 4: add contacts here (deliberately not in alphabetical order)
        contacts.put("Grace Hopper", new Contact("Grace Hopper", "+1 212 555 0142"));
        contacts.put("Ada Lovelace", new Contact("Ada Lovelace", "+1 617 555 0101"));
        contacts.put("Katherine Johnson", new Contact("Katherine Johnson", "+1 757 555 0177"));
        contacts.put("Alan Turing", new Contact("Alan Turing", "+44 20 7946 0958"));
        contacts.put("Charles Babbage", new Contact("Charles Babbage", "+44 20 7946 0123"));

        // Step 5: look up a contact
        System.out.println("=== Lookup ===");
        lookUp(contacts, "Ada Lovelace");
        lookUp(contacts, "Linus Torvalds");
        System.out.println();

        // Step 6: print sorted list
        printSorted(contacts);

        // Optional: remove a contact, then print the list again
        // removeContact(contacts, "Alan Turing");
        // System.out.println();
        // printSorted(contacts);
    }

    // Looks up a contact by name and prints it, or a not-found message.
    static void lookUp(HashMap<String, Contact> contacts, String name) {
        System.out.println("Searching for: " + name);
        Contact found = contacts.get(name);
        if (found == null) {
            System.out.println("Contact not found.");
        } else {
            System.out.println(found);
        }
    }

    // Copies the contacts into an ArrayList, sorts by name, and prints them.
    static void printSorted(HashMap<String, Contact> contacts) {
        ArrayList<Contact> sorted = new ArrayList<>(contacts.values());
        sorted.sort((a, b) -> a.getName().compareTo(b.getName()));

        System.out.println("=== All Contacts ===");
        for (Contact c : sorted) {
            System.out.println(c);
        }
    }

    // Optional "Go Further" step: removes the contact with this name.
    static void removeContact(HashMap<String, Contact> contacts, String name) {
        // TODO: your turn (see notes)
    }
}
