package Service;

import Data.Model.Room;
import Data.Model.RoomType;
import Data.Repository.RoomRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RoomServiceTest {

    private RoomRepository roomRepository;
    private RoomService roomService;

    @BeforeEach
    void setUp() {
        roomRepository = new RoomRepository();
        roomService = new RoomService(roomRepository);

        // Add sample rooms
        Room room1 = new Room();
        room1.setId(1);
        room1.setRoomType(RoomType.STANDARD);
        room1.setPrice(200.0);
        room1.setAvailable(true);

        Room room2 = new Room();
        room2.setId(2);
        room2.setRoomType(RoomType.DELUXE);
        room2.setPrice(350.0);
        room2.setAvailable(false);

        Room room3 = new Room();
        room3.setId(3);
        room3.setRoomType(RoomType.STANDARD);
        room3.setPrice(250.0);
        room3.setAvailable(true);

        roomRepository.add(room1);
        roomRepository.add(room2);
        roomRepository.add(room3);
    }

    @Test
    void findRoomById() {
        Room found = roomService.findRoomById(1);
        assertNotNull(found);
        assertEquals(1, found.getId());

        Room notFound = roomService.findRoomById(10);
        assertNull(notFound);
    }

    @Test
    void findRoomByType() {
        Room found = roomService.findRoomByType(RoomType.STANDARD);
        assertNotNull(found);
        assertEquals(RoomType.STANDARD, found.getRoomType());

        Room notFound = roomService.findRoomByType(RoomType.SUITE);
        assertNull(notFound);
    }

    @Test
    void deleteRoom() {
        roomService.deleteRoom(2);

        Room deleted = roomRepository.findById(2);
        assertNull(deleted);
    }

    @Test
    void getAvailableRooms() {
        List<Room> available = roomService.getAvailableRooms(true);

        assertEquals(2, available.size());
        assertTrue(available.stream().allMatch(Room::isAvailable));
    }

    @Test
    void getUnavailableRooms() {
        List<Room> unavailable = roomService.getUnavailableRooms(false);

        assertEquals(1, unavailable.size());
        assertFalse(unavailable.get(0).isAvailable());
    }
}
