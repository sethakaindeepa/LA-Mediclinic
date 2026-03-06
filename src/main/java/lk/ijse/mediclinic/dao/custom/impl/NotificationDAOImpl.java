package lk.ijse.mediclinic.dao.custom.impl;

import lk.ijse.mediclinic.dao.CrudUtil;
import lk.ijse.mediclinic.dao.custom.NotificationDAO;
import lk.ijse.mediclinic.entity.Notification;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class NotificationDAOImpl implements NotificationDAO {

    @Override
    public boolean save(Notification entity) throws SQLException{
         return CrudUtil.execute(
                 "INSERT INTO notification (patient_id, message) VALUES (?,?)",
                 entity.getPatientId(),
                 entity.getMessage()
         );
    }

    @Override
    public boolean update(Notification entity) throws SQLException {
        return false;
    }

    @Override
    public String getPatientContact(String patientId) throws SQLException{


        ResultSet rs = CrudUtil.execute(
                "SELECT contact_number FROM patient WHERE patient_id = ?",
                patientId
        );

        if(rs.next()){
            return rs.getString("contact_number");
        }
        return null;
    }

    @Override
    public boolean delete(String id)throws SQLException{
        return CrudUtil.execute(
                "DELETE FROM notification WHERE notification_id=?",
                id
        );
    }

    @Override
    public Notification search(String id)throws SQLException{

        ResultSet rs = CrudUtil.execute(
                "SELECT * FROM notification WHERE notification_id=?",
                id
        );

        if(rs.next()){
            return new Notification(
                    rs.getString("notification_id"),
                    rs.getString("patient_id"),
                    rs.getString("message")
            );
        }
        return null;
    }

    @Override
    public List<Notification> getAll() throws SQLException {
        return List.of();
    }
}
