package lk.ijse.mediclinic.bo.custom;

import lk.ijse.mediclinic.dto.RoomDTO;

import java.sql.SQLException;
import java.util.List;

public interface RoomBO extends SuperBO{
    public boolean saveRoom(RoomDTO roomDTO)throws SQLException;
    public boolean updateRoom(RoomDTO roomDTO)throws SQLException;
    public boolean deleteRoom(String id)throws SQLException;
    public RoomDTO searchRoom(String id)throws SQLException;
    public List<RoomDTO> getAllRooms()throws SQLException;
}
