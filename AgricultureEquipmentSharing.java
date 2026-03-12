import java.util.*;

// ADT Class
class Equipment {

    String owner;
    String phone;
    String equipmentName;
    int amount;
    String time;

    Equipment(String owner, String phone, String equipmentName, int amount, String time) {
        this.owner = owner;
        this.phone = phone;
        this.equipmentName = equipmentName;
        this.amount = amount;
        this.time = time;
    }
}

public class AgricultureEquipmentSharing {

    static Scanner sc = new Scanner(System.in);

    // LinkedList to store equipment
    static LinkedList<Equipment> equipmentList = new LinkedList<>();

    // Stack to store booking history
    static Stack<String> bookingHistory = new Stack<>();


    // Insert Operation
    static void addEquipment() {

        System.out.println("\nEnter Owner Name:");
        String owner = sc.nextLine();

        System.out.println("Enter Phone Number:");
        String phone = sc.nextLine();

        System.out.println("Enter Equipment Name:");
        String name = sc.nextLine();

        System.out.println("Enter Amount (₹):");
        int amount = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Time Required:");
        String time = sc.nextLine();

        Equipment e = new Equipment(owner, phone, name, amount, time);

        equipmentList.add(e);

        System.out.println("Equipment Added Successfully!");
    }


    // Traversal Operation
    static void displayEquipment() {

        if (equipmentList.isEmpty()) {
            System.out.println("No Equipment Available.");
            return;
        }

        System.out.println("\nAvailable Equipments:");

        for (Equipment e : equipmentList) {

            System.out.println("----------------------------");
            System.out.println("Owner: " + e.owner);
            System.out.println("Phone: " + e.phone);
            System.out.println("Equipment: " + e.equipmentName);
            System.out.println("Amount: ₹" + e.amount);
            System.out.println("Time Required: " + e.time);

        }

        System.out.println("----------------------------");
    }


    // Searching Operation
    static void searchEquipment() {

        System.out.println("\nEnter Equipment Name to Search:");
        String search = sc.nextLine();

        boolean found = false;

        for (Equipment e : equipmentList) {

            if (e.equipmentName.equalsIgnoreCase(search)) {

                System.out.println("\nEquipment Found:");
                System.out.println("Owner: " + e.owner);
                System.out.println("Phone: " + e.phone);
                System.out.println("Amount: ₹" + e.amount);

                found = true;
            }
        }

        if (!found) {
            System.out.println("Equipment Not Found.");
        }
    }


    // Booking Equipment
    static void bookEquipment() {

        System.out.println("\nEnter Equipment Name to Book:");
        String book = sc.nextLine();

        for (Equipment e : equipmentList) {

            if (e.equipmentName.equalsIgnoreCase(book)) {

                System.out.println("\nEquipment Booked Successfully!");
                System.out.println("Contact Owner: " + e.phone);

                bookingHistory.push(book); // Stack operation

                return;
            }
        }

        System.out.println("Equipment Not Available.");
    }


    // Display Booking History
    static void showBookingHistory() {

        if (bookingHistory.isEmpty()) {
            System.out.println("No Bookings Yet.");
            return;
        }

        System.out.println("\nBooking History:");

        while (!bookingHistory.isEmpty()) {
            System.out.println(bookingHistory.pop());
        }
    }


    // Main Method
    public static void main(String[] args) {

        int choice;

        while (true) {

            System.out.println("\n===== Agriculture Equipment Sharing System =====");
            System.out.println("1. Add Equipment");
            System.out.println("2. Display Equipment");
            System.out.println("3. Search Equipment");
            System.out.println("4. Book Equipment");
            System.out.println("5. Show Booking History");
            System.out.println("6. Exit");

            System.out.println("Enter your choice:");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addEquipment();
                    break;

                case 2:
                    displayEquipment();
                    break;

                case 3:
                    searchEquipment();
                    break;

                case 4:
                    bookEquipment();
                    break;

                case 5:
                    showBookingHistory();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }

        }

    }
}