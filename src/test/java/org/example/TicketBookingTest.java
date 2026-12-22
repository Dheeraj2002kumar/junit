package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("TicketBooking Custom Exception Tests")
class TicketBookingTest {

    @Test
    @DisplayName("Test 1: Booking more seats than available throws SeatsUnavailableException")
    void testBookingExceedsSeats() {
        TicketBooking booking = new TicketBooking(3);

        SeatsUnavailableException exception = assertThrows(
                SeatsUnavailableException.class,
                () -> booking.bookTickets(5),
                "FAILED: Booking 5 seats when only 3 exist should throw SeatsUnavailableException"
        );
        assertEquals("Only 3 seats left", exception.getMessage());
    }

    @Test
    @DisplayName("Test 2: Booking zero or negative seats throws IllegalArgumentException")
    void testInvalidSeatCount() {
        TicketBooking booking = new TicketBooking(10);

        assertThrows(
                IllegalArgumentException.class,
                () -> booking.bookTickets(0),
                "FAILED: Booking 0 seats should throw IllegalArgumentException"
        );
    }

    @Test
    @DisplayName("Test 3: Valid booking updates remaining seats cleanly")
    void testSuccessfulBooking() throws SeatsUnavailableException {
        TicketBooking booking = new TicketBooking(10);
        int remaining = booking.bookTickets(4);
        assertEquals(6, remaining, "FAILED: Remaining seats should be 6 after booking 4 of 10");
    }
}
