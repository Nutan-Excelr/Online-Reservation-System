package task.example;
import java.util.*;

class User {
    String username;
    String password;

    User(String username, String password) {
        this.username = username;
        this.password = password;
    }
}

class Train {
    String trainNumber;
    String trainName;

    Train(String trainNumber, String trainName) {
        this.trainNumber = trainNumber;
        this.trainName = trainName;
    }
}

class Reservation {
    static int counter = 1000;
    int pnr;
    String name;
    String trainNumber;
    String trainName;
    String classType;
    String dateOfJourney;
    String from;
    String to;

    Reservation(String name, String trainNumber, String trainName, String classType,
                String dateOfJourney, String from, String to) {
        this.pnr = counter++;
        this.name = name;
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.classType = classType;
        this.dateOfJourney = dateOfJourney;
        this.from = from;
        this.to = to;
    }

    void display() {
        System.out.println("PNR: " + pnr);
        System.out.println("Name: " + name);
        System.out.println("Train No: " + trainNumber);
        System.out.println("Train Name: " + trainName);
        System.out.println("Class: " + classType);
        System.out.println("Date: " + dateOfJourney);
        System.out.println("From: " + from + " To: " + to);
    }
}

public class ReservationSystem {
    static Scanner sc = new Scanner(System.in);
    static List<User> users = new ArrayList<>();
    static List<Train> trainList = new ArrayList<>();
    static List<Reservation> reservations = new ArrayList<>();

    public static void main(String[] args) {
        users.add(new User("admin", "1234")); // default user
        loadTrains(); // Load train details

        System.out.println("=== Online Reservation System ===");
        if (login()) {
            int choice;
            do {
                System.out.println("\n1. Make Reservation");
                System.out.println("2. Cancel Reservation");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1 -> makeReservation();
                    case 2 -> cancelReservation();
                    case 3 -> System.out.println("Thank you for using the system.");
                    default -> System.out.println("Invalid choice.");
                }
            } while (choice != 3);
        } else {
            System.out.println("Login failed. Exiting...");
        }
    }

    static void loadTrains() {
        trainList.add(new Train("12345", "Rajdhani Express"));
        trainList.add(new Train("54321", "Shatabdi Express"));
        trainList.add(new Train("11111", "Duronto Express"));
        trainList.add(new Train("22222", "Karnataka Express"));
        trainList.add(new Train("33333", "Deccan Queen"));
    }

    static boolean login() {
        System.out.print("Enter username: ");
        String uname = sc.nextLine();
        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        for (User u : users) {
            if (u.username.equals(uname) && u.password.equals(pass)) {
                System.out.println("Login successful!");
                return true;
            }
        }
        return false;
    }

    static void makeReservation() {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("Available Trains:");
        for (Train t : trainList) {
            System.out.println("Train No: " + t.trainNumber + " - " + t.trainName);
        }

        System.out.print("Enter train number: ");
        String trainNumber = sc.nextLine();
        String trainName = getTrainName(trainNumber);
        System.out.println("Train Name: " + trainName);

        System.out.print("Enter class type (e.g., Sleeper, AC): ");
        String classType = sc.nextLine();
        System.out.print("Enter date of journey (dd-mm-yyyy): ");
        String date = sc.nextLine();
        System.out.print("From: ");
        String from = sc.nextLine();
        System.out.print("To: ");
        String to = sc.nextLine();

        Reservation r = new Reservation(name, trainNumber, trainName, classType, date, from, to);
        reservations.add(r);
        System.out.println("Reservation successful! Your PNR is: " + r.pnr);
    }

    static void cancelReservation() {
        System.out.print("Enter PNR to cancel: ");
        int pnr = sc.nextInt();
        sc.nextLine(); // consume newline

        Reservation found = null;
        for (Reservation r : reservations) {
            if (r.pnr == pnr) {
                found = r;
                break;
            }
        }

        if (found != null) {
            System.out.println("Reservation Found:");
            found.display();
            System.out.print("Confirm cancellation (yes/no): ");
            String confirm = sc.nextLine();
            if (confirm.equalsIgnoreCase("yes")) {
                reservations.remove(found);
                System.out.println("Reservation cancelled.");
            } else {
                System.out.println("Cancellation aborted.");
            }
        } else {
            System.out.println("PNR not found.");
        }
    }

    static String getTrainName(String trainNumber) {
        for (Train t : trainList) {
            if (t.trainNumber.equals(trainNumber)) {
                return t.trainName;
            }
        }
        return "Train Not Found";
    }
}
