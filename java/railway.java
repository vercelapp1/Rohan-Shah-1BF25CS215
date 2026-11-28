import java.util.InputMismatchException;
import java.util.Scanner;

// 3. Custom exception for already booked seats
class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

// Main Reservation class
class Reservation {
    private boolean[] seats;
    private final int totalSeats;

    public Reservation(int totalSeats) {
        this.totalSeats = totalSeats;
        // Index 0 is unused so seat numbers align naturally with 1 to totalSeats
        this.seats = new boolean[totalSeats + 1]; 
    }

    // Method to reserve a seat
    public void reserveSeat(int seatNumber) throws SeatAlreadyBookedException {
        // 1. Handle invalid seat numbers using a built-in unchecked exception
        if (seatNumber < 1 || seatNumber > totalSeats) {
            throw new IllegalArgumentException(
                "Invalid seat number: " + seatNumber + ". Please choose a seat between 1 and " + totalSeats + "."
            );
        }

        // 3. Throw custom exception if the seat is already taken
        if (seats[seatNumber]) {
            throw new SeatAlreadyBookedException(
                "Seat number " + seatNumber + " is already booked. Please select another seat."
            );
        }

        // Mark seat as booked
        seats[seatNumber] = true;
        System.out.println("Success! Seat number " + seatNumber + " has been reserved.");
    }

    public void displaySeats() {
        System.out.print("Seat Status: ");
        for (int i = 1; i <= totalSeats; i++) {
            System.out.print("[" + i + ":" + (seats[i] ? "Booked" : "Available") + "] ");
        }
        System.out.println("\n");
    }
}

public class RailwayReservationSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Reservation trainCoach = new Reservation(5); // Coach with 5 seats

        System.out.println("=== Railway Reservation Management System ===");

        while (true) {
            trainCoach.displaySeats();
            System.out.print("Enter seat number to reserve (1-5) or 0 to exit: ");
            
            boolean isTransactionSuccessful = false;

            try {
                // 2. Throws InputMismatchException if user enters non-integer text
                int seatNumber = scanner.nextInt();

                if (seatNumber == 0) {
                    System.out.println("Exiting system...");
                    break;
                }

                // Attempt to reserve the seat
                trainCoach.reserveSeat(seatNumber);
                isTransactionSuccessful = true;

            // 4. Multiple catch clauses for different failure scenarios
            } catch (InputMismatchException e) {
                System.out.println("Input Error: Invalid input type. Please enter a valid numeric seat number.");
                scanner.nextLine(); // Clear the invalid input from the scanner buffer
            } catch (IllegalArgumentException e) {
                System.out.println("Range Error: " + e.getMessage());
            } catch (SeatAlreadyBookedException e) {
                System.out.println("Booking Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected Error: " + e.getMessage());
            } finally {
                // 5. Always executes to report the transaction status
                String status = isTransactionSuccessful ? "COMPLETED" : "FAILED / ABORTED";
                System.out.println(">> Transaction Status: " + status + "\n---------------------------------------------");
            }
        }

        scanner.close();
    }
}
