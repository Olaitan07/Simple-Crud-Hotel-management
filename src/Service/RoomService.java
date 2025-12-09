package Service;

import Data.Model.Room;
import Data.Model.RoomType;
import Data.Repository.RoomRepository;

import java.util.ArrayList;
import java.util.List;
public class RoomService {
        private RoomRepository roomRepository;

        public RoomService(RoomRepository roomRepository) {
            this.roomRepository = roomRepository;
        }


        //find room by ID
        public Room findRoomById(int id) {
            Room foundRoom = roomRepository.findById(id);
            if (foundRoom != null) {
                return foundRoom;
            }
            return null;
        }

        // find room by type
        public Room findRoomByType(RoomType roomType) {
            Room foundRoomType = roomRepository.findByRoomType(roomType);
            if (foundRoomType != null) {
                return foundRoomType;
            }
            return null;
        }

        // delete a room
        public void deleteRoom(int id) {
            roomRepository.delete(id);
        }


        // Find all available or unavailable rooms
        public List<Room> getAvailableRooms(boolean isAvailable) {
            return roomRepository.findByIsAvailable(true);
        }
        // find all unavailable room
        public List<Room> getUnavailableRooms(boolean isAvailble){
            return roomRepository.findByIsAvailable(false);

        }
    }





