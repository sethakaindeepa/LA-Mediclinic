package lk.ijse.mediclinic.dao.custom;

import lk.ijse.mediclinic.dao.CrudDAO;

import lk.ijse.mediclinic.entity.Appointment;


import java.sql.SQLException;
import java.util.List;

public interface AppointmentDAO extends CrudDAO<Appointment> {

    public List<String> getAllPatientIds() throws SQLException;
    public List<Appointment> getAppointmentsByPatientId(String patientId) throws SQLException;
    public List<Appointment> getStatusByPatientId(String patientId) throws SQLException;
    public boolean updatePaymentStatus(String appointmentId)throws SQLException;
}
