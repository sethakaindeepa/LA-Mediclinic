package lk.ijse.mediclinic.dao.custom.impl;

import lk.ijse.mediclinic.dao.CrudUtil;
import lk.ijse.mediclinic.dao.custom.PaymentDAO;
import lk.ijse.mediclinic.entity.Payment;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PaymentDAOImpl implements PaymentDAO {

    @Override
    public boolean save(Payment entity)throws SQLException{
       return CrudUtil.execute(
               "INSERT INTO payment(appointment_id, amount, payment_date) VALUES (?,?,CURDATE())",
               entity.getAppointment_id(),
               entity.getAmount()
       );
    }

    @Override
    public boolean update(Payment entity) throws SQLException {
        return false;
    }

    @Override
    public boolean delete(String id)throws SQLException{
        return CrudUtil.execute("DELETE FROM payment WHERE payment_id=?",
                id);
    }

    @Override
    public Payment search(String id)throws SQLException{

        ResultSet rs = CrudUtil.execute(
                "SELECT * FROM payment WHERE payment_id=?",
                id
        );

        if(rs.next()){
            return new Payment(
                    rs.getString("payment_id"),
                    rs.getString("amount"),
                    rs.getDate("payment_date"),
                    rs.getString("appointment_id")
            );
        }
        return null;
    }

    @Override
    public List<Payment> getAll() throws SQLException {
        return List.of();
    }
}
