import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter The Number Of Rows");
        int Rows= scan.nextInt();
        System.out.println("Enter The Number Of Columns");
        int Columns=scan.nextInt();
        char[][] seats=new char[Rows][Columns];
        int totalSeats=Rows*Columns;
        System.out.println("Enter The Number Of Movies");
        int n=scan.nextInt();
        String[] movieNames = new String[n];
        scan.nextLine();
        System.out.println("Enter The Movie Name");
        for (int i = 0; i < n; i++) {
            movieNames[i] = scan.nextLine();
        }
        for (int i = 0; i < Rows; i++) {
            for (int j = 0; j < Columns; j++) {
                seats[i][j] = 'O';
            }
        }
        int row,seat;
        int choice;
        do {
            System.out.println("1. Display Seats\n");
            System.out.println("2. Book Seat\n");
            System.out.println("3. Cancel Booking\n");
            System.out.println("4. Show All Movies\n");
            System.out.println("5. Show Available and Booked Seats\n");
            System.out.println("0. Exit");
            System.out.println("Enter Your Choice");
            choice=scan.nextInt();
            switch (choice) {
                case 1:
                {
                    for (int i = 0; i <Rows; i++) {
                        for (int j = 0; j < Columns; j++) {
                            System.out.print(seats[i][j] + " ");
                        }
                        System.out.println();
                    }
                    break;
                }
                case 2: {
                    System.out.println("Enter Seat Number:");
                    int seatNumber = scan.nextInt();
                    row = seatNumber / 10;
                    seat = seatNumber % 10;
                    if (row < 1 || row > Rows || seat < 1 || seat > Columns) {
                        System.out.println("Invalid Seat");
                    } else if (seats[row - 1][seat - 1] == 'O') {
                        seats[row - 1][seat - 1] = 'X';
                        System.out.println("Booking Successful");
                        int bookedcount = 0;
                        for (int i = 0; i < Rows; i++) {
                            for (int j = 0; j < Columns; j++) {
                                if (seats[i][j] == 'X') {
                                    bookedcount++;
                                }
                            }
                        }
                        double occupancy = (bookedcount * 100.0) / totalSeats;
                        if (occupancy > 80) {
                            System.out.println("Almost Full!");
                        }
                    } else {
                        System.out.println("Seat Already Booked");
                    }
                    break;
                }
                case 3: {
                    System.out.println("Enter Seat Number:");
                    int seatNumber = scan.nextInt();
                    row = seatNumber / 10;
                    seat = seatNumber % 10;
                    if (row < 1 || row > Rows || seat < 1 || seat > Columns) {
                        System.out.println("Invalid Seat");
                    } else if (seats[row - 1][seat - 1] == 'X') {
                        seats[row - 1][seat - 1] = 'O';
                        System.out.println("Booking Cancelled Successfully");
                    } else {
                        System.out.println("Seat is not booked");
                    }
                    break;
                }

                case 4: {
                    for (int i=0;i<movieNames.length;i++)
                        System.out.println(movieNames[i]);
                    break;
                }
                case 5: {
                    int availablecount=0;
                    int bookedcount=0;
                    for (int i=0;i<Rows;i++){
                        for (int j=0;j<Columns;j++)
                            if (seats[i][j]=='O')
                                availablecount++;
                            else
                                bookedcount++;
                    }
                    System.out.println("Available Seats:"+availablecount);
                    System.out.println("Booked Seats:"+bookedcount);
                        break;
                    }
                case 0: {
                    System.out.println("Thank you for using Cinema Booking System!");
                    System.out.println("Goodbye!");
                    break;
                }
                default:
                    System.out.println("Invalid Choice!");
            }

            }while (choice!=0);


            }

    }

