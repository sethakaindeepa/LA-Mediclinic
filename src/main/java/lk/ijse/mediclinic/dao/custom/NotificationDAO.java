package lk.ijse.mediclinic.dao.custom;

import lk.ijse.mediclinic.dao.CrudDAO;
import lk.ijse.mediclinic.entity.Notification;

import java.sql.SQLException;

public interface NotificationDAO extends CrudDAO<Notification> {

    public String getPatientContact(String patientId) throws SQLException;

}
