package lk.ijse.mediclinic.bo.custom.impl;

import lk.ijse.mediclinic.bo.custom.NotificationBO;
import lk.ijse.mediclinic.dao.DAOFactory;
import lk.ijse.mediclinic.dao.custom.NotificationDAO;
import lk.ijse.mediclinic.dto.NotificationDTO;
import lk.ijse.mediclinic.entity.Notification;

import java.sql.SQLException;

public class NotificationBOImpl implements NotificationBO {
    NotificationDAO notificationDAO = (NotificationDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.NOTIFICATION);

    @Override
    public boolean saveNotification(NotificationDTO notificationDTO)throws SQLException{
        return notificationDAO.save(new Notification(
                notificationDTO.getPatientId(),
                notificationDTO.getMessage()
        ));
    }

    @Override
    public String getPatientContact(String patientId)throws SQLException{
        return notificationDAO.getPatientContact(patientId);
    }

    @Override
    public boolean deleteNotification(String id)throws SQLException{
        return notificationDAO.delete(id);
    }

    @Override
    public NotificationDTO searchNotification(String id)throws SQLException{
        Notification notification = notificationDAO.search(id);
        return new NotificationDTO(
                notification.getNotificationId(),
                notification.getPatientId(),
                notification.getMessage()
        );
    }
}
