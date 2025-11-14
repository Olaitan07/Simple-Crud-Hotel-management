package Data.Repository;

import Data.Model.Room;
import Data.Model.RoomType;

import java.util.ArrayList;
import java.util.List;

public class RoomRepository {
    private List<Room> rooms = new ArrayList<>();

    //add to the list
    public void add(Room room) {
        rooms.add(room);
    }

    // get all room
    public List<Room> findAllRoom() {
        return rooms;
    }

    //findRoomById
    public Room findById(int id) {
        for (int i = 0; i < rooms.size(); i++) {
            if (rooms.get(i).getId() == id) {
                return rooms.get(i);
            }
        }
        return null;
    }

    // find room by availability
    public List<Room> findByIsAvailable(boolean isAvailable) {
        List<Room> result = new ArrayList<>();
        for (Room room : rooms) {
            if (room.isAvailable() == isAvailable) {
                result.add(room);
            }
        }
        return result;
    }


    // find room by type
    public Room findByRoomType(RoomType roomType) {
        for (int i = 0; i < rooms.size(); i++) {
            if (rooms.get(i).getRoomType() == roomType) {
                return rooms.get(i);
            }
        }
        return null;
    }


    //update the room
    public void update(Room room) {
        for (int i = 0; i < rooms.size(); i++) {
            if (rooms.get(i).getId() == room.getId()) {
                rooms.set(i, room);
                break;
            }
        }
    }

    //delete a room
    public void delete(int id) {
        for (int i = 0; i < rooms.size(); i++) {
            if (rooms.get(i).getId() == id) {
                rooms.remove(i);
                break;
            }
        }
    }
}