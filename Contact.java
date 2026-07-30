import java.util.Scanner;

class EnhancedString {
    String name, mob;

    // Constructor
    EnhancedString(String name, String mob) {
        this.name = toTitleCase(name);
        this.mob = mob;
    }

    // Convert to Title Case
    String toTitleCase(String str) {
        String[] words = str.split(" ");
        String result = "";

        for (String w : words) {
            result += w.substring(0, 1).toUpperCase()
                    + w.substring(1).toLowerCase() + " ";
        }

        return result.trim();
    }

    // Get name
    String getName() {
        return name;
    }

    // Display contact
    void display() {
        System.out.println(name + " : " + mob);
    }
}

public class Contact {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of contacts: ");
        int num = sc.nextInt();
        sc.nextLine();

        EnhancedString[] contact = new EnhancedString[num];

        // Input contacts
        for (int i = 0; i < num; i++) {

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter mobile number: ");
            String mob = sc.nextLine();

            contact[i] = new EnhancedString(name, mob);
        }

        // Display contacts
        System.out.println("\nContacts:");
        for (EnhancedString c : contact) {
            c.display();
        }

        // Search by prefix
        System.out.print("\nEnter prefix to search: ");
        String pre = sc.nextLine();

        boolean found = false;

        for (EnhancedString c : contact) {
            if (c.getName().startsWith(pre)) {
                c.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Contact not found");
        }

        // Sorting
        for (int i = 0; i < num - 1; i++) {
            for (int j = i + 1; j < num; j++) {

                if (contact[i].getName()
                        .compareTo(contact[j].getName()) > 0) {

                    EnhancedString temp = contact[i];
                    contact[i] = contact[j];
                    contact[j] = temp;
                }
            }
        }

        // Display sorted contacts
        System.out.println("\nSorted Contacts:");
        for (EnhancedString c : contact) {
            c.display();
        }
    }
}