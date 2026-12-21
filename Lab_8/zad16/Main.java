package zad16;

public class Main {
    static void main() {
        Seat[] seats = {
                new Seat(1),
                new Seat(2),
                new Seat(6),
                new Seat(9)
        };

        ReservationService rs = new ReservationService(seats);
        try {
            rs.reserve(1);
        }
        catch (InvalidSeatException e) {
            System.out.println("Siedzenie o tym numerze nie istnieje!");
        }

        try {
            rs.reserve(1);
        }
        catch (InvalidSeatException | SeatAlreadyReservedException e) {
            System.out.println("Problem w rezerwacji!");
            System.out.println(e.getMessage());
        }

    }
}
