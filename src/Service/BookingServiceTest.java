package Service;

import DTO.Request.BookingRequestDTO;
import Data.Model.Booking;
import Data.Model.Customer;
import Data.Model.Room;
import Data.Repository.BookingRepository;
import Data.Repository.CustomerRepository;
import Data.Repository.RoomRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class BookingServiceTest {
    private BookingRepository bookingRepository;
    private RoomRepository roomRepository;
    private CustomerRepository customerRepository;
    private BookingService bookingService;


    @BeforeEach
    void setUp() {
        bookingRepository = new BookingRepository();
        roomRepository = new RoomRepository();
        customerRepository = new CustomerRepository();

        bookingService = new BookingService(roomRepository, customerRepository, bookingRepository);
    }

    @Test
    void addNewBooking() {
        Room room = new Room();
        Customer customer = new Customer();

        BookingRequestDTO dto = new BookingRequestDTO();
        dto.setRoom(room);
        dto.setCustomer(customer);
        dto.setCheckInDate(LocalDate.of(2025, 1, 10));
        dto.setCheckOutDate(LocalDate.of(2025, 1, 15));

        // Act
        bookingService.addNewBooking(dto);

        // Assert
        assertEquals(1, bookingRepository.getAllBookings().size());
        assertEquals(room, bookingRepository.getAllBookings().get(0).getRoom());
        assertEquals(customer, bookingRepository.getAllBookings().get(0).getCustomer());

    }

    @Test
    void listAllBoooking() {
        Booking booking = new Booking();
        booking.setId(1);
        bookingRepository.add(booking);

        // Act
        bookingService.ListAllBoooking();

        // Assert
        assertEquals(1, bookingRepository.getAllBookings().size());
    }

    @Test
    void findBookingByCustomerID() {
        // Arrange
        Customer customer = new Customer();
        customer.setId(10);  // <-- IMPORTANT

        Booking booking = new Booking();
        booking.setId(1);
        booking.setCustomer(customer);
        bookingRepository.add(booking);

        // Act
        Booking found = bookingService.findBookingByCustomerID(10);

        // Assert
        assertNotNull(found);
        assertEquals(10, found.getCustomer().getId());
    }


    @Test
    void findBookingByRoomId() {

        // Arrange
        Room room = new Room();
        room.setId(5);

        Booking booking = new Booking();
        booking.setId(1);
        booking.setRoom(room);

        bookingRepository.add(booking);

        // Act
        Booking found = bookingRepository.findBookingByRoomID(5);

        // Assert
        assertNotNull(found);
        assertEquals(5, found.getRoom().getId());
    }


    @Test
    void isRoomBooked() {

        Room room = new Room();
        room.setId(2);  // MUST SET THIS!

        Booking booking = new Booking();
        booking.setId(1);
        booking.setRoom(room);
        booking.setCheckInDate(LocalDate.of(2025, 1, 1));
        booking.setCheckOutDate(LocalDate.of(2025, 1, 5));

        bookingRepository.add(booking);

        // Act
        Booking found = bookingService.isRoomBooked(
                2,
                LocalDate.of(2025, 1, 2),
                LocalDate.of(2025, 1, 3)
        );

        // Assert
        assertNotNull(found);
        assertEquals(2, found.getRoom().getId());
    }

    @Test
    void findBookingById() {
        // Arrange
        Booking booking = new Booking();
        booking.setId(99);
        bookingRepository.add(booking);

        // Act
        Booking found = bookingRepository.findBookingById(99);

        // Assert
        assertNotNull(found);
        assertEquals(99, found.getId());
    }
    }
