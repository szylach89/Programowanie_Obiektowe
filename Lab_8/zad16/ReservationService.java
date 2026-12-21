package zad16;

public class ReservationService {
    public Seat[] seats;

    public ReservationService(Seat[] seats) {
        this.seats = seats;
    }

    public void reserve(int seatNumber){
        if (seatNumber <= 0) {
            throw new InvalidSeatException("Nieprawidłowy numer siedzenia");
        }

        for (Seat s : seats) {
            if (s.seatNumber == seatNumber) {
                if (s.isReserved) {
                    throw new SeatAlreadyReservedException("Siedzenie już zajęte");
                }
                else {
                    s.isReserved = true;
                    break;
                }
            }
        }
    }
}
