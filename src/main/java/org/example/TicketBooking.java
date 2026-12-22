package org.example;

public class TicketBooking {
    private int availableSeats;

    public TicketBooking(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public int bookTickets(int requestedSeats) throws SeatsUnavailableException {
        if (requestedSeats <= 0) {
            throw new IllegalArgumentException("Requested seats must be greater than zero");
        }
        if (requestedSeats > availableSeats) {
            throw new SeatsUnavailableException("Only " + availableSeats + " seats left");
        }
        availableSeats -= requestedSeats;
        return availableSeats;
    }
}
