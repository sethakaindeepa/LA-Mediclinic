package lk.ijse.mediclinic.dao.custom.impl;

import lk.ijse.mediclinic.dao.CrudUtil;
import lk.ijse.mediclinic.dao.custom.RoomDAO;
import lk.ijse.mediclinic.entity.Room;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoomDAOImpl implements RoomDAO {

    @Override
    public boolean save(Room entity) throws SQLException{
        return CrudUtil.execute(
                "INSERT INTO room (room_number,doctor_id) VALUES (?,?)",
                entity.getRoom_number(),
                entity.getDoctor_id()
        );
    }

    @Override
    public boolean update(Room entity) throws SQLException{
        return CrudUtil.execute(
                "UPDATE room SET room_number=?,doctor_id=? WHERE room_id=?",
                entity.getRoom_number(),
                entity.getDoctor_id(),
                entity.getRoom_id()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException{
        return CrudUtil.execute(
                "DELETE FROM room WHERE room_id=?",
                id
        );
    }

    @Override
    public Room search(String id) throws SQLException{

        ResultSet rs = CrudUtil.execute(
                "SELECT * FROM room WHERE room_id=?",
                id
        );

        if(rs.next()){
             return new Room(
                     rs.getString("room_id"),
                     rs.getString("room_number"),
                     rs.getString("doctor_id")
             );
        }
        return null;
    }

    @Override
    public List<Room> getAll() throws SQLException{


        ResultSet rs = CrudUtil.execute(
                "SELECT * FROM room ORDER BY room_id DESC"
        );

        List<Room> roomlist = new ArrayList<>();

        while(rs.next()){

            Room room = new Room(
                    rs.getString("room_id"),
                    rs.getString("room_number"),
                    rs.getString("doctor_id")
            );

            roomlist.add(room);
        }
        return roomlist;
    }
}
