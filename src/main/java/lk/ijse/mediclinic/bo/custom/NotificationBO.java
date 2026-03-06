package lk.ijse.mediclinic.bo.custom;

import lk.ijse.mediclinic.dto.NotificationDTO;

import java.sql.SQLException;

public interface NotificationBO extends SuperBO{
    public boolean saveNotification(NotificationDTO notificationDTO)throws SQLException;
    public String getPatientContact(String patientId)throws SQLException;
    public boolean deleteNotification(String id)throws SQLException;
    public NotificationDTO searchNotification(String id)throws SQLException;
}
