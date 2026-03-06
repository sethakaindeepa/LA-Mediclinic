package lk.ijse.mediclinic.bo.custom.impl;

import lk.ijse.mediclinic.bo.custom.RoomBO;
import lk.ijse.mediclinic.dao.DAOFactory;
import lk.ijse.mediclinic.dao.custom.RoomDAO;
import lk.ijse.mediclinic.dto.RoomDTO;
import lk.ijse.mediclinic.entity.Room;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoomBOImpl implements RoomBO {

    RoomDAO roomDAO = (RoomDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.ROOM);

    @Override
    public boolean saveRoom(RoomDTO roomDTO)throws SQLException{
        return roomDAO.save(new Room(
                roomDTO.getRoom_number(),
                roomDTO.getDoctor_id()
        ));
    }

    @Override
    public boolean updateRoom(RoomDTO roomDTO)throws SQLException{
        return roomDAO.update(new Room(
                roomDTO.getRoom_id(),
                roomDTO.getRoom_number(),
                roomDTO.getDoctor_id()

        ));
    }

    @Override
    public boolean deleteRoom(String id)throws SQLException{
        return roomDAO.delete(id);
    }

    @Override
    public RoomDTO searchRoom(String id)throws SQLException{
        Room room = roomDAO.search(id);
        return new RoomDTO(
                room.getRoom_id(),
                room.getRoom_number(),
                room.getDoctor_id()
        );
    }

    @Override
    public List<RoomDTO> getAllRooms()throws SQLException{
        List<Room> rooms = roomDAO.getAll();
        List<RoomDTO> roomDTO = new ArrayList<>();
        for(Room room:rooms){
            roomDTO.add(new RoomDTO(
                    room.getRoom_id(),
                    room.getRoom_number(),
                    room.getDoctor_id()
            ));
        }
        return roomDTO;
    }
}
