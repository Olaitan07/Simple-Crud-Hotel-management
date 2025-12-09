package Service;

import DTO.Request.BookingRequestDTO;
import DTO.Response.BookingResponseDTO;
import Data.Model.Booking;
import Data.Model.Customer;
import Data.Repository.BookingRepository;
import Data.Repository.CustomerRepository;
import Data.Repository.RoomRepository;

import java.time.LocalDate;
import java.util.List;

public class BookingService {
    private RoomRepository roomRepository;
    private CustomerRepository customerRepository;
    private BookingRepository bookingRepository;

    public BookingService(RoomRepository roomRepository, CustomerRepository customerRepository, BookingRepository bookingRepository) {
        this.roomRepository = roomRepository;
        this.customerRepository = customerRepository;
        this.bookingRepository = bookingRepository;
    }

    //add booking
    public BookingResponseDTO addNewBooking(BookingRequestDTO bookingRequestDTO){
        int id = bookingRepository.getAllBookings().size() +1;
        Booking newBooking = new Booking();
        newBooking.setId(id);
        newBooking.setRoom(bookingRequestDTO.getRoom());
        newBooking.setCustomer(bookingRequestDTO.getCustomer());
        newBooking.setCheckInDate(bookingRequestDTO.getCheckInDate());
        newBooking.setCheckOutDate(bookingRequestDTO.getCheckOutDate());
        bookingRepository.add(newBooking);
        BookingResponseDTO responseDTO = new BookingResponseDTO();
        responseDTO.setMessage("new book added successfully");
        return responseDTO;

    }
    // get all bookings
    public void ListAllBoooking (){
        bookingRepository.getAllBookings();

    }
    // find Booking by customerID
    public Booking findBookingByCustomerID(int customerId){
        return bookingRepository.findBookingByCustomerID(customerId);
    }

    // find booking by roomId
    public void findBookingByRoomId (int roomId ){
        Booking findBookingByRoom = bookingRepository.findBookingByRoomID(roomId);
        if(findBookingByRoom !=null){
            System.out.println("Find Booking " + " " + findBookingByRoom.getRoom());
        }else{
            System.out.println("find null");
        }
    }
    //is room booked
    public Booking isRoomBooked (int roomId, LocalDate checkInDate , LocalDate checkOutDate){
         Booking BookedRoom = bookingRepository.isRoomBooked(roomId,checkInDate,checkOutDate);
         if (BookedRoom !=null){
             return BookedRoom;
        }
         return null;
    }
    //find Booking by id
    public void findBookingById(int id){
      Booking bookingId =  bookingRepository.findBookingById(id);
        System.out.println("find booking " + bookingId.getId());
    }
}
