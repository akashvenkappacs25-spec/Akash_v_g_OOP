import java.util.InputMismatchException;
import java.util.Scanner;


class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}


class Reservation {
    private boolean[] seats;
    private final int totalSeats;

    public Reservation(int totalSeats) {
        this.totalSeats = totalSeats;

        this.seats = new boolean[totalSeats];
    }


    public void reserveSeat(int seatNumber) throws SeatAlreadyBookedException, IllegalArgumentException {

        if (seatNumber < 1 || seatNumber > totalSeats) {
            throw new IllegalArgumentException("Invalid seat number! Please choose a seat between 1 and " + totalSeats + ".");
        }


        int seatIndex = seatNumber - 1;

        if (seats[seatIndex]) {
            throw new SeatAlreadyBookedException("Seat number " + seatNumber + " is already booked. Please select another seat.");
        }


        seats[seatIndex] = true;
        System.out.println("Success! Seat number " + seatNumber + " has been reserved.");
    }

    public void displaySeats() {
        System.out.print("Current Seat Status: ");
        for (int i = 0; i < totalSeats; i++) {
            System.out.print("[" + (i + 1) + ":" + (seats[i] ? "Booked" : "Available") + "] ");
        }
        System.out.println("\n");
    }
}


public class RailwayReservationSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Reservation trainCoach = new Reservation(5);
        boolean continueBooking = true;

        System.out.println("=== Welcome to the Railway Reservation Management System ===");

        while (continueBooking) {
            trainCoach.displaySeats();
            boolean isTransactionSuccessful = false;

            try {
                System.out.print("Enter seat number to reserve (1-5) or 0 to exit: ");
                int seatNumber = scanner.nextInt();

                if (seatNumber == 0) {
                    continueBooking = false;
                    System.out.println("Exiting system...");
                    continue;
                }


                trainCoach.reserveSeat(seatNumber);
                isTransactionSuccessful = true;

            } catch (InputMismatchException e) {

                System.out.println("Input Error: Invalid input type. Please enter a valid numeric seat number.");
                scanner.nextLine(); 

            } catch (IllegalArgumentException e) {
               
                System.out.println("Validation Error: " + e.getMessage());

            } catch (SeatAlreadyBookedException e) {
                
                System.out.println("Booking Error: " + e.getMessage());

            } catch (Exception e) {
               
                System.out.println("System Error: An unexpected error occurred - " + e.getMessage());

            } finally {
               
                if (continueBooking) {
                    String status = isTransactionSuccessful ? "COMPLETED SUCCESSFULLY" : "FAILED / INCOMPLETE";
                    System.out.println(">> Transaction Status: " + status);
                    System.out.println("------------------------------------------------------------");
                }
            }
        }

        scanner.close();
        System.out.println("Thank you for using the Railway Reservation System.");
    }
}
