import java.util.*;

// Passenger Node (Linked List)
class Passenger {
    int id;
    String name;
    int priority;
    Passenger next;

    Passenger(int id, String name, int priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.next = null;
    }
}

public class WaitlistSystem {

    // Linked List Head (CO2)
    static Passenger head = null;

    // Hash Table for Fast Lookup (CO4)
    static HashMap<Integer, Passenger> passengerMap = new HashMap<>();

    // Priority Queue for Upgrade (CO3)
    static PriorityQueue<Passenger> upgradeQueue =
            new PriorityQueue<>((a, b) -> b.priority - a.priority);

    // Add Passenger
    public static void addPassenger(int id, String name, int priority) {

        Passenger newPassenger = new Passenger(id, name, priority);

        if (head == null) {
            head = newPassenger;
        } else {
            Passenger temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newPassenger;
        }

        passengerMap.put(id, newPassenger);
        upgradeQueue.add(newPassenger);

        System.out.println("Passenger added to waitlist.");
    }

    // Display Waitlist
    public static void displayWaitlist() {

        if (head == null) {
            System.out.println("Waitlist is empty.");
            return;
        }

        Passenger temp = head;

        System.out.println("\nCurrent Waitlist:");
        while (temp != null) {
            System.out.println("ID: " + temp.id +
                    " | Name: " + temp.name +
                    " | Priority: " + temp.priority);
            temp = temp.next;
        }
    }

    // Linear Search (CO1)
    public static void searchPassenger(int id) {

        Passenger temp = head;

        while (temp != null) {
            if (temp.id == id) {
                System.out.println("Passenger Found -> Name: " + temp.name);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Passenger not found.");
    }

    // Cancel Passenger
    public static void cancelPassenger(int id) {

        if (head == null)
            return;

        if (head.id == id) {
            head = head.next;
            passengerMap.remove(id);
            System.out.println("Passenger cancelled.");
            return;
        }

        Passenger temp = head;

        while (temp.next != null) {

            if (temp.next.id == id) {
                temp.next = temp.next.next;
                passengerMap.remove(id);
                System.out.println("Passenger cancelled.");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Passenger not found.");
    }

    // Upgrade Passenger using Priority Queue (CO3)
    public static void upgradePassenger() {

        if (upgradeQueue.isEmpty()) {
            System.out.println("No passengers for upgrade.");
            return;
        }

        Passenger p = upgradeQueue.poll();

        System.out.println("Passenger Upgraded -> " + p.name +
                " (Priority: " + p.priority + ")");
    }

    // Fast Lookup using Hash Table (CO4)
    public static void lookupPassenger(int id) {

        Passenger p = passengerMap.get(id);

        if (p != null) {
            System.out.println("Lookup Success -> " + p.name);
        } else {
            System.out.println("Passenger not found.");
        }
    }

    // Main Menu
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== WAITLIST MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Passenger");
            System.out.println("2. Display Waitlist");
            System.out.println("3. Search Passenger");
            System.out.println("4. Cancel Passenger");
            System.out.println("5. Upgrade Passenger");
            System.out.println("6. Fast Lookup");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Passenger ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Priority (1-Normal, 2-Senior, 3-VIP): ");
                    int priority = sc.nextInt();

                    addPassenger(id, name, priority);
                    break;

                case 2:
                    displayWaitlist();
                    break;

                case 3:
                    System.out.print("Enter Passenger ID to search: ");
                    int sid = sc.nextInt();
                    searchPassenger(sid);
                    break;

                case 4:
                    System.out.print("Enter Passenger ID to cancel: ");
                    int cid = sc.nextInt();
                    cancelPassenger(cid);
                    break;

                case 5:
                    upgradePassenger();
                    break;

                case 6:
                    System.out.print("Enter Passenger ID for lookup: ");
                    int lid = sc.nextInt();
                    lookupPassenger(lid);
                    break;

                case 7:
                    System.out.println("Exiting system...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}