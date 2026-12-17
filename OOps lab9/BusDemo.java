
class BusReservation {
    boolean booked = false;

    void bookWithoutSync(String name) {
        if (!booked) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            booked = true;
            System.out.println(name + " booked the seat");
        } else {
            System.out.println(name + " failed to book");
        }
    }

    synchronized void bookWithSync(String name) {
        if (!booked) {
            booked = true;
            System.out.println(name + " booked the seat");
        } else {
            System.out.println(name + " failed to book");
        }
    }
}

public class BusDemo {
    public static void main(String[] args)
            throws InterruptedException {

        System.out.println("Without Synchronization");

        BusReservation b1 = new BusReservation();

        Thread t1 = new Thread(() ->
                b1.bookWithoutSync("Customer 1"));

        Thread t2 = new Thread(() ->
                b1.bookWithoutSync("Customer 2"));

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("\nWith Synchronization");

        BusReservation b2 = new BusReservation();

        Thread t3 = new Thread(() ->
                b2.bookWithSync("Customer 1"));

        Thread t4 = new Thread(() ->
                b2.bookWithSync("Customer 2"));

        t3.start();
        t4.start();

        t3.join();
        t4.join();
    }
}
