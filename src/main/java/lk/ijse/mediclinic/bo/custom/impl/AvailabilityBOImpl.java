package lk.ijse.mediclinic.bo.custom.impl;

import lk.ijse.mediclinic.bo.custom.AvailabilityBO;
import lk.ijse.mediclinic.dao.DAOFactory;
import lk.ijse.mediclinic.dao.custom.AvailabilityDAO;
import lk.ijse.mediclinic.dto.AvailabilityDTO;
import lk.ijse.mediclinic.entity.Availability;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AvailabilityBOImpl implements AvailabilityBO {

    AvailabilityDAO availabilityDAO = (AvailabilityDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.AVAILABILITY);

    @Override
    public boolean saveDoctor(AvailabilityDTO availabilityDTO)throws SQLException{
        return availabilityDAO.save(new Availability(
                availabilityDTO.getName(),
                availabilityDTO.getSpeciality(),
                availabilityDTO.getAvailability_status()
        ));
    }

    @Override
    public boolean updateDoctor(AvailabilityDTO availabilityDTO)throws SQLException{
        return availabilityDAO.update(new Availability(
                availabilityDTO.getDoctor_id(),
                availabilityDTO.getName(),
                availabilityDTO.getSpeciality(),
                availabilityDTO.getAvailability_status()

        ));
    }

    @Override
    public boolean deleteDoctor(String id)throws SQLException{
        return availabilityDAO.delete(id);
    }

    @Override
    public AvailabilityDTO searchDoctor(String id)throws SQLException{
        Availability availability = availabilityDAO.search(id);
        return new AvailabilityDTO(
                availability.getDoctor_id(),
                availability.getName(),
                availability.getSpeciality(),
                availability.getAvailability_status()

        );
    }

    @Override
    public List<AvailabilityDTO> getAllDoctors() throws SQLException{
        List<Availability> availabilities=availabilityDAO.getAll();
        List<AvailabilityDTO> availabilityDTO = new ArrayList<>();
        for(Availability availability:availabilities){
            availabilityDTO.add(new AvailabilityDTO(
                    availability.getDoctor_id(),
                    availability.getName(),
                    availability.getSpeciality(),
                    availability.getAvailability_status()
            ));
        }
        return availabilityDTO;
    }
}
