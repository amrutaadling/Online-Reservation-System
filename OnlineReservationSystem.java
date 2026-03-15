import java.util.*;

class Reservation {
    String name;
    int trainNo;
    String trainName;
    String classType;
    String date;
    String from;
    String to;
    int pnr;

    Reservation(String name, int trainNo, String trainName, String classType,
                String date, String from, String to, int pnr) {
        this.name = name;
        this.trainNo = trainNo;
        this.trainName = trainName;
        this.classType = classType;
        this.date = date;
        this.from = from;
        this.to = to;
        this.pnr = pnr;
    }
}

public class OnlineReservationSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Reservation> list = new ArrayList<>();
    static int pnrCounter = 1001;

    public static void main(String[] args) {

        if(login()) {
            int choice;

            do {
                System.out.println("\n--- ONLINE RESERVATION SYSTEM ---");
                System.out.println("1. Reservation");
                System.out.println("2. Cancellation");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch(choice) {
                    case 1:
                        reservation();
                        break;

                    case 2:
                        cancellation();
                        break;

                    case 3:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

            } while(choice != 3);
        }

    }

    // LOGIN MODULE
    static boolean login() {

        String username = "admin";
        String password = "1234";

        System.out.println("---- LOGIN ----");
        System.out.print("Enter Login ID: ");
        String id = sc.next();

        System.out.print("Enter Password: ");
        String pass = sc.next();

        if(id.equals(username) && pass.equals(password)) {
            System.out.println("Login Successful");
            return true;
        }
        else {
            System.out.println("Invalid Login");
            return false;
        }
    }

    // RESERVATION MODULE
    static void reservation() {

        sc.nextLine();

        System.out.println("\n--- Reservation Form ---");

        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Train Number: ");
        int trainNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Train Name: ");
        String trainName = sc.nextLine();

        System.out.print("Enter Class Type: ");
        String classType = sc.nextLine();

        System.out.print("Enter Date of Journey: ");
        String date = sc.nextLine();

        System.out.print("From: ");
        String from = sc.nextLine();

        System.out.print("To: ");
        String to = sc.nextLine();

        int pnr = pnrCounter++;

        Reservation r = new Reservation(name, trainNo, trainName, classType, date, from, to, pnr);
        list.add(r);

        System.out.println("Reservation Successful!");
        System.out.println("Your PNR Number: " + pnr);
    }

    // CANCELLATION MODULE
    static void cancellation() {

        System.out.print("\nEnter PNR Number: ");
        int pnr = sc.nextInt();

        for(int i = 0; i < list.size(); i++) {

            if(list.get(i).pnr == pnr) {

                Reservation r = list.get(i);

                System.out.println("\nPassenger Name: " + r.name);
                System.out.println("Train No: " + r.trainNo);
                System.out.println("Train Name: " + r.trainName);
                System.out.println("From: " + r.from);
                System.out.println("To: " + r.to);

                System.out.print("Confirm Cancellation (yes/no): ");
                String confirm = sc.next();

                if(confirm.equalsIgnoreCase("yes")) {
                    list.remove(i);
                    System.out.println("Ticket Cancelled Successfully");
                }
                else {
                    System.out.println("Cancellation Aborted");
                }

                return;
            }
        }

        System.out.println("PNR Not Found");
    }
}