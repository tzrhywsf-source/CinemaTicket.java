import java.util.Scanner;
public class CinemaTicket {

    public static void displaySeats(char[][] seats){

        for(int i = 0 ; i<5; i++){
           for(int j = 0 ; j<6 ; j++)
           {
               System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
    }

static void bookSeat (char [][] seats , Scanner scan ){
    System.out.println("Enter Row Number ");
    int row = scan.nextInt();
    System.out.println("Enter Col Number");
    int seat = scan.nextInt();
    if (row<1||row>5||seat<1||seat>6){
        System.out.println("Invalid Seat");
    }
    else if (seats[row-1][seat-1]=='X' )
    {
        System.out.println("Seat Already Booked");
    }
else {
        System.out.println("Booking Successful");
    }
}

static void cancelBooking (char[][]seats , Scanner scan){

    System.out.println("Enter Row Number:");
    int row = scan.nextInt();
    System.out.println("Enter Seat Number:");
    int seat = scan.nextInt();
    if(row<1||row>5||seat<1||seat>6)
    {
        System.out.println("Invalid Seat.");
    }
    else if (seats[row-1][seat-1]=='O')
    {
        System.out.println("seat is not Booked.");
    }
    else
    {
     seats[row-1][seat-1]= 'O';
        System.out.println("Booking cancelled Successfully!");
    }

    }


static void showMovies (String [] movieNames){

for(int i = 0 ; i< movieNames.length; i++)
    {
        System.out.println(movieNames[i]);
    }
}


static void showSeatsCount(char [][] seats) {


    int available = 0;
    int booked = 0;
    for (int i = 0; i < seats.length; i++) {
        for (int j = 0; j < seats[i].length; j++) {

            if (seats[i][j] == 'O') {
                available++;
            } else {
                booked++;
            }
        }

    }
    System.out.println("Available Seats:" + available);

    System.out.println("Booked Seats:" + booked);
}


    public static void main(String[] args) {
Scanner scan = new Scanner (System.in);

        System.out.println("Welcome to Cinema Ticket Booking System");
        char [][] seats = new char [5][6];
        for (int i=0 ; i<5 ; i++ ){
            for(int j = 0; j<6 ;j++){
                seats [i][j]= 'O';
            }
        }
        String [] movieNames= {"Superman","Avatar","Mincraft","Inside Out", "F1"};
while (true) {
    int mainMenu = 0;
    mainMenu = scan.nextInt();
    switch (mainMenu) {

        case 1:
            displaySeats(seats);
            break;
        case 2:
            bookSeat(seats, scan);
            break;
        case 3:
            cancelBooking(seats, scan);
            break;
        case 4:
            showMovies(movieNames);
            break;
        case 5:
            showSeatsCount(seats);
            break;
        default:
            System.out.println("Exit");


    }
}
    }
}
