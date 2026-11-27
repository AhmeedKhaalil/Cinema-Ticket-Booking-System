import java.util.Scanner;

public class Main {

    public static void displaySeats(char[][] seats) {

        for (int i = 0; i < seats.length; i++) {

            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
            }

            System.out.println();
        }
    }

    public static void bookSeat(Scanner scan, char[][] seats) {

        System.out.println("Enter Seat Number:");

        int seatNumber = scan.nextInt();

        int row = seatNumber / 10;
        int seat = seatNumber % 10;

        if (row < 1 || row > seats.length ||
                seat < 1 || seat > seats[0].length) {

            System.out.println("Invalid Seat");
        }

        else if (seats[row - 1][seat - 1] == 'O') {

            seats[row - 1][seat - 1] = 'X';

            System.out.println("Booking Successful");

            int bookedcount = countBookedSeats(seats);

            int totalSeats = seats.length * seats[0].length;

            double occupancy = (bookedcount * 100.0) / totalSeats;

            if (occupancy > 80) {
                System.out.println("Almost Full!");
            }
        }

        else {
            System.out.println("Seat Already Booked");
        }
    }

    public static void cancelBooking(Scanner scan, char[][] seats) {

        System.out.println("Enter Seat Number:");

        int seatNumber = scan.nextInt();

        int row = seatNumber / 10;
        int seat = seatNumber % 10;

        if (row < 1 || row > seats.length ||
                seat < 1 || seat > seats[0].length) {

            System.out.println("Invalid Seat");
        }

        else if (seats[row - 1][seat - 1] == 'X') {

            seats[row - 1][seat - 1] = 'O';

            System.out.println("Booking Cancelled Successfully");
        }

        else {
            System.out.println("Seat is not booked");
        }
    }

    public static void showMovies(String[] movieNames) {

        for (int i = 0; i < movieNames.length; i++) {
            System.out.println(movieNames[i]);
        }
    }

    public static int countBookedSeats(char[][] seats) {

        int bookedcount = 0;

        for (int i = 0; i < seats.length; i++) {

            for (int j = 0; j < seats[i].length; j++) {

                if (seats[i][j] == 'X') {
                    bookedcount++;
                }
            }
        }

        return bookedcount;
    }

    public static void showSeatStatus(char[][] seats) {

        int availablecount = 0;
        int bookedcount = 0;

        for (int i = 0; i < seats.length; i++) {

            for (int j = 0; j < seats[i].length; j++) {

                if (seats[i][j] == 'O') {
                    availablecount++;
                }

                else {
                    bookedcount++;
                }
            }
        }

        System.out.println("Available Seats: " + availablecount);
        System.out.println("Booked Seats: " + bookedcount);
    }

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter The Number Of Rows");
        int Rows = scan.nextInt();

        System.out.println("Enter The Number Of Columns");
        int Columns = scan.nextInt();

        char[][] seats = new char[Rows][Columns];

        System.out.println("Enter The Number Of Movies");
        int n = scan.nextInt();

        String[] movieNames = new String[n];

        scan.nextLine();

        for (int i = 0; i < n; i++) {

            System.out.println("Enter Movie Name:");
            movieNames[i] = scan.nextLine();
        }

        for (int i = 0; i < Rows; i++) {

            for (int j = 0; j < Columns; j++) {
                seats[i][j] = 'O';
            }
        }

        int choice;

        do {

            System.out.println("1. Display Seats");
            System.out.println("2. Book Seat");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Show All Movies");
            System.out.println("5. Show Available and Booked Seats");
            System.out.println("0. Exit");

            System.out.println("Enter Your Choice");

            choice = scan.nextInt();

            switch (choice) {

                case 1:
                    displaySeats(seats);
                    break;

                case 2:
                    bookSeat(scan, seats);
                    break;

                case 3:
                    cancelBooking(scan, seats);
                    break;

                case 4:
                    showMovies(movieNames);
                    break;

                case 5:
                    showSeatStatus(seats);
                    break;

                case 0:
                    System.out.println("Thank you for using Cinema Booking System!");
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 0);

    }
}
