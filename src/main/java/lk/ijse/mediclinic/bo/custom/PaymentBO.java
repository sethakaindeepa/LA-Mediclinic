package lk.ijse.mediclinic.bo.custom;

import lk.ijse.mediclinic.dto.PaymentDTO;
import net.sf.jasperreports.engine.JRException;

import java.sql.SQLException;

public interface PaymentBO extends SuperBO {
    public boolean makePayment(String appointment_id,String amount) throws SQLException;
    public boolean deletePayment(String id)throws SQLException;
    public PaymentDTO searchPayment(String id)throws SQLException;
    public void printPaymentReport()throws SQLException, JRException;
}
