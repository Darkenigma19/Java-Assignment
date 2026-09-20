// Create a ticket booking system where multiple users (threads) attempt to book tickets simultaneously. Use synchronization to prevent overselling of tickets.
class TicketSystem {
    private int availableTickets = 5;

    public synchronized void bookTicket(String name, int ticketsToBook) {
        if (availableTickets >= ticketsToBook) {
            System.out.println(name + " booked " + ticketsToBook + " tickets successfully.");
            availableTickets -= ticketsToBook;
        } else {
            System.out.println(name + " failed to book. Tickets available: " + availableTickets);
        }
    }
}

public class P07_SyncMethodTicket {
    public static void main(String[] args) {
        TicketSystem system = new TicketSystem();

        Runnable task = () -> {
            String threadName = Thread.currentThread().getName();
            system.bookTicket(threadName, 2);
        };

        Thread t1 = new Thread(task, "User 1");
        Thread t2 = new Thread(task, "User 2");
        Thread t3 = new Thread(task, "User 3");

        t1.start();
        t2.start();
        t3.start();
    }
}
