package Data.Repository;

import Data.Model.Booking;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookingRepository {

    private List<Booking> bookings = new ArrayList<>();

    // Add new booking
    public void add(Booking booking) {
        bookings.add(booking);
    }

    // Find booking by ID
    public Booking findBookingById(int id) {
        for (Booking booking : bookings) {
            if (booking.getId() == id) {
                return booking;
            }
        }
        return null;
    }

    // Get all bookings
    public List<Booking> getAllBookings() {
        return bookings;
    }

    // Delete booking by ID
    public void delete(int id) {
        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).getId() == id) {
                bookings.remove(i);
                break;
            }
        }
    }

    // Find booking by CUSTOMER ID
    public Booking findBookingByCustomerID(int customerId) {
        for (Booking booking : bookings) {
            if (booking.getCustomer().getId() == customerId) {
                return booking;
            }
        }
        return null;
    }

    // Find booking by ROOM ID
    public Booking findBookingByRoomID(int roomId) {
        for (Booking booking : bookings) {
            if (booking.getRoom().getId() == roomId) {
                return booking;
            }
        }
        return null;
    }

    // Check if a room is already booked
    public Booking isRoomBooked(int roomId, LocalDate checkInDate, LocalDate checkOutDate) {
        for (Booking booking : bookings) {
            if (booking.getRoom().getId() == roomId) {


                return booking;
            }
        }
        return null;
    }
}

