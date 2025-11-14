import DTO.Request.BookingRequestDTO;
import DTO.Request.CustomerRequestDTO;
import DTO.Response.BookingResponseDTO;
import DTO.Response.CustomerResponseDTO;
import Data.Model.Booking;
import Data.Model.Customer;
import Data.Model.Room;
import Data.Model.RoomType;
import Data.Repository.BookingRepository;
import Data.Repository.CustomerRepository;
import Data.Repository.RoomRepository;
import Service.BookingService;
import Service.CustomerService;
import Service.RoomService;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        RoomRepository roomRepository = new RoomRepository();
        RoomService roomService = new RoomService(roomRepository);
        CustomerRepository customerRepository = new CustomerRepository();
        CustomerService customerService = new CustomerService(customerRepository);
        BookingRepository bookingRepository = new BookingRepository();
        BookingService bookingService = new BookingService(roomRepository,customerRepository,bookingRepository);

        // Create and add rooms
        Room room1 = new Room();
        room1.setId(1);
        room1.setRoomType(RoomType.EXECUTIVE);
        room1.setPrice(5000.0);
        room1.setAvailable(true);
        roomRepository.add(room1);

        Room room2 = new Room();
        room2.setId(2);
        room2.setRoomType(RoomType.REGULAR);
        room2.setPrice(8500.0);
        room2.setAvailable(true);
        roomRepository.add(room2);

        Room room3 = new Room();
        room3.setId(3);
        room3.setRoomType(RoomType.VIP);
        room3.setPrice(8530.0);
        room3.setAvailable(false);
        roomRepository.add(room3);

        Room room4 = new Room();
        room4.setId(4);
        room4.setRoomType(RoomType.EXECUTIVE);
        room4.setPrice(8550.0);
        room4.setAvailable(false);
        roomRepository.add(room4);

        System.out.println(" Rooms added successfully!");

        //  List available rooms
        System.out.println(" Available Rooms:");
        List<Room> availableRooms = roomService.getAvailableRooms(true);
        for (int i = 0; i < availableRooms.size(); i++) {
            System.out.println(availableRooms.get(i).getRoomType() + " - " + availableRooms.get(i).getPrice());
        }
        // List unavailable rooms
        System.out.println("Unavailable Rooms");
        List<Room> unavailableRooms = roomService.getUnavailableRooms(false);
        for(int i=0; i<unavailableRooms.size(); i++){
            System.out.println(unavailableRooms.get(i).getRoomType() + " _ " + unavailableRooms.get(i).getPrice());
        }

        // Create and add customer
        CustomerRequestDTO customerRequest = new CustomerRequestDTO();
        customerRequest.setName("Lukman Taiwo");
        customerRequest.setEmail("lukman@example.com");
        customerRequest.setPhoneNumber("08012345678");
        customerRequest.setCustomerId(102);
        customerService.addNewCustomer(customerRequest);

        CustomerRequestDTO customerRequest2 = new CustomerRequestDTO();
        customerRequest2.setName("james Taiwo");
        customerRequest2.setEmail("luk@example.com");
        customerRequest2.setPhoneNumber("080452345678");
        customerRequest2.setCustomerId(103);
        customerService.addNewCustomer(customerRequest2);

        CustomerRequestDTO customerRequest3 = new CustomerRequestDTO();
        customerRequest3.setName("mes Taiwo");
        customerRequest3.setEmail("luk@example.com");
        customerRequest3.setPhoneNumber("080452345678");
        customerRequest3.setCustomerId(104);
        customerService.addNewCustomer(customerRequest3);

        CustomerResponseDTO customerResponse = customerService.addNewCustomer(customerRequest);
        System.out.println(customerResponse.getMessage());


        Customer customer = customerService.getCustomerByEmail("lukman@example.com");
        System.out.println("Customer ID is  " + customer.getId());

        // Create a booking request

        BookingRequestDTO bookingRequest = new BookingRequestDTO();
        bookingRequest.setCustomer(customer);
        bookingRequest.setRoom(room1);
        bookingRequest.setCheckInDate(LocalDate.of(2025, 11, 15));
        bookingRequest.setCheckOutDate(LocalDate.of(2025, 11, 18));

        BookingResponseDTO bookingResponse = bookingService.addNewBooking(bookingRequest);
        System.out.println(bookingResponse.getMessage());

        // Check if a room is booked
        Booking bookedRoom = bookingService.isRoomBooked(1, LocalDate.of(2025, 11, 15), LocalDate.of(2025, 11, 18));
        if (bookedRoom != null) {
            System.out.println("Room ID " + bookedRoom.getRoom().getId() + " is already booked.");
        } else {
            System.out.println("Room is available.");
        }

        // Find bookings by customer ID
        System.out.println("find booking by customer ID");
        Booking result = bookingService.findBookingByCustomerID(customerRequest.getCustomerId());
        if(result !=null){
            System.out.println("Booking found for customer: " + result.getId());
        }else {
            System.out.println("No booking found for this customer.");
        }



        // Delete a room
        roomService.deleteRoom(2);
        System.out.println("Room with ID 2 deleted!");
    }
    //
}