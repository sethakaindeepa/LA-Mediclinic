package lk.ijse.mediclinic.bo.custom.impl;

import lk.ijse.mediclinic.bo.custom.PaymentBO;
import lk.ijse.mediclinic.dao.DAOFactory;
import lk.ijse.mediclinic.dao.custom.AppointmentDAO;
import lk.ijse.mediclinic.dao.custom.PaymentDAO;
import lk.ijse.mediclinic.db.DBConnection;
import lk.ijse.mediclinic.dto.PaymentDTO;
import lk.ijse.mediclinic.entity.Payment;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class PaymentBOImpl implements PaymentBO {
    PaymentDAO paymentDAO = (PaymentDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PAYMENT);
    AppointmentDAO appointmentDAO = (AppointmentDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.APPOINTMENT);

    @Override
    public boolean makePayment(String appointment_id,String amount) throws SQLException{
        Connection conn = DBConnection.getInstance().getConnection();
        try{
            conn.setAutoCommit(false);

            Payment payment = new Payment(
                    null,
                    amount,
                    null,
                    appointment_id
            );
            boolean isSaved = paymentDAO.save(payment);
            boolean isUpdated = appointmentDAO.updatePaymentStatus(appointment_id);

            if(isSaved && isUpdated){
                conn.commit();
                return true;
            }else{
                conn.rollback();
                return false;
            }
        }catch (Exception e){
                conn.rollback();
                throw e;
        }finally {
            conn.setAutoCommit(true);
        }
    }

    @Override
    public boolean deletePayment(String id)throws SQLException{
            return paymentDAO.delete(id);
    }

    @Override
    public PaymentDTO searchPayment(String id)throws SQLException{
        Payment payment = paymentDAO.search(id);

        return new PaymentDTO(
                payment.getPayment_id(),
                payment.getAmount(),
                payment.getPayment_date(),
                payment.getAppointment_id()

        );

    }

    @Override
    public void printPaymentReport()throws SQLException, JRException {


        Connection conn = DBConnection.getInstance().getConnection();


        InputStream inputStream = getClass().getResourceAsStream("/reports/payment_report.jrxml");
        if (inputStream == null) {
            throw new JRException("Report file not found in resources!");
        }


        JasperReport jasperReport = JasperCompileManager.compileReport(inputStream);


        Map<String, Object> params = new HashMap<>();


        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, conn);


        JasperViewer.viewReport(jasperPrint, false);

    }
}
