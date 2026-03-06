package lk.ijse.mediclinic.bo.custom;

import lk.ijse.mediclinic.dto.AppointmentDTO;
import lk.ijse.mediclinic.dto.AppointmentNotificationDTO;
import lk.ijse.mediclinic.dto.AppointmentPaymentDTO;

import java.sql.SQLException;
import java.util.List;

public interface AppointmentBO extends SuperBO{
    public boolean saveAppointment(AppointmentDTO appointmentDTO) throws SQLException;
    public boolean updateAppointment(AppointmentDTO appointmentDTO) throws SQLException;
    public boolean deleteAppointment(String id)throws SQLException;
    public AppointmentDTO searchAppointment(String id)throws SQLException;
    public List<AppointmentDTO> getAllAppointments() throws SQLException;
    public List<String> getAllPatientIds()throws SQLException;
    public List<AppointmentPaymentDTO> getAppointmentsByPatientId(String id)throws SQLException;
    public List<AppointmentNotificationDTO> getStatusByPatientId(String id)throws SQLException;
}
