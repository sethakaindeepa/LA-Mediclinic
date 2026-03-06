package lk.ijse.mediclinic.bo.custom;

import lk.ijse.mediclinic.dto.AvailabilityDTO;

import java.sql.SQLException;
import java.util.List;

public interface AvailabilityBO extends SuperBO{
    public boolean saveDoctor(AvailabilityDTO availabilityDTO)throws SQLException;
    public boolean updateDoctor(AvailabilityDTO availabilityDTO)throws SQLException;
    public boolean deleteDoctor(String id)throws SQLException;
    public AvailabilityDTO searchDoctor(String id)throws SQLException;
    public List<AvailabilityDTO> getAllDoctors() throws SQLException;
}
