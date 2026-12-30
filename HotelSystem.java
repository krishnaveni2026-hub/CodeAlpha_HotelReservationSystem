import java.io.*;
import java.util.*;

public class HotelSystem {
    static ArrayList<Room> rooms = new ArrayList<>();
    static HashMap<Integer, String> bookings = new HashMap<>();
    static Scanner sc = new Scanner(System.in);
    static final String FILE = "bookings.txt";

    public static void main(String[] args) throws IOException {
        rooms.add(new Room(101, "Standard", 1000));
        rooms.add(new Room(102, "Standard", 1000));
        rooms.add(new Room(201, "Deluxe", 2000));
        rooms.add(new Room(301, "Suite", 3500));
        load();

        while (true) {
            String c = ask("\n1.View rooms 2.Search 3.Book 4.Cancel 5.Bookings 6.Exit: ");
            if (c.equals("1")) {
                for (Room r : rooms) System.out.println(r);
            } else if (c.equals("2")) {
                String type = ask("Category (Standard/Deluxe/Suite): ");
                for (Room r : rooms)
                    if (r.category.equalsIgnoreCase(type)) System.out.println(r);
            } else if (c.equals("3")) {
                book();
            } else if (c.equals("4")) {
                cancel();
            } else if (c.equals("5")) {
                if (bookings.isEmpty()) System.out.println("No bookings.");
                for (int n : bookings.keySet())
                    System.out.println(find(n) + " | Guest: " + bookings.get(n));
            } else if (c.equals("6")) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    static String ask(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    static Room find(int number) {
        for (Room r : rooms)
            if (r.number == number) return r;
        return null;
    }

    static Room askRoom() {
        try {
            return find(Integer.parseInt(ask("Room number: ")));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    static void book() throws IOException {
        Room r = askRoom();
        if (r == null || !r.available) {
            System.out.println("Room not available.");
            return;
        }
        String name = ask("Guest name: ");
        if (!ask("Pay Rs." + r.price + "? (yes/no): ").equalsIgnoreCase("yes")) {
            System.out.println("Payment cancelled.");
            return;
        }
        r.available = false;
        bookings.put(r.number, name);
        save();
        System.out.println("Payment successful. Room booked!");
    }

    static void cancel() throws IOException {
        Room r = askRoom();
        if (r == null || r.available) {
            System.out.println("No booking found.");
            return;
        }
        r.available = true;
        bookings.remove(r.number);
        save();
        System.out.println("Booking cancelled.");
    }

    static void save() throws IOException {
        try (PrintWriter out = new PrintWriter(FILE)) {
            for (int n : bookings.keySet())
                out.println(n + "," + bookings.get(n));
        }
    }

    static void load() throws IOException {
        File f = new File(FILE);
        if (!f.exists()) return;
        try (Scanner in = new Scanner(f)) {
            while (in.hasNextLine()) {
                String[] p = in.nextLine().split(",", 2);
                Room r = find(Integer.parseInt(p[0]));
                r.available = false;
                bookings.put(r.number, p[1]);
            }
        }
    }
}