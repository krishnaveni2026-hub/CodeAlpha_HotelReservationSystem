public class Room {
    int number;
    String category;
    double price;
    boolean available = true;

    Room(int number, String category, double price) {
        this.number = number;
        this.category = category;
        this.price = price;
    }

    public String toString() {
        return "Room " + number + " | " + category + " | Rs." + price
                + (available ? " | Available" : " | Booked");
    }
}