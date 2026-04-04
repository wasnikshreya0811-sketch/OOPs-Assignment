class RailwayReservation {

    int seats = 1;

    synchronized void bookTicket(String name) {
        if (seats > 0) {
            System.out.println(name + " booked ticket successfully");
            seats--;
        } else {
            System.out.println("No tickets available");
        }
    }

    public static void main(String[] args) {
        RailwayReservation rr = new RailwayReservation();

        Thread t1 = new Thread(() -> rr.bookTicket("User1"));
        Thread t2 = new Thread(() -> rr.bookTicket("User2"));

        t1.start();
        t2.start();
    }
}