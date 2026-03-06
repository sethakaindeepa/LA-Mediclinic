package lk.ijse.mediclinic.dao.custom.impl;

import lk.ijse.mediclinic.dao.custom.AppointmentDAO;
import lk.ijse.mediclinic.dao.CrudUtil;

import lk.ijse.mediclinic.entity.Appointment;



import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAOImpl implements AppointmentDAO {

    @Override
    public boolean save(Appointment entity) throws SQLException{
         return CrudUtil.execute(
                 "INSERT INTO appointment(patient_id,doctor_id,receptionist_id,date,time,status,is_paid) VALUES(?,?,?,?,?,?,?)",
                 entity.getPatId(),
                 entity.getDocId(),
                 entity.getRecId(),
                 entity.getDate(),
                 entity.getTime(),
                 entity.getStatus(),
                 entity.getIsPaid()
         );


    }

    @Override
    public boolean update(Appointment entity) throws SQLException {
        return CrudUtil.execute(
                "UPDATE appointment SET patient_id=?,doctor_id=?,receptionist_id=?,date=?,time=?,status=?,is_paid=? WHERE appointment_id=?",
                entity.getPatId(),
                entity.getDocId(),
                entity.getRecId(),
                entity.getDate(),
                entity.getTime(),
                entity.getStatus(),
                entity.getIsPaid(),
                entity.getAppId()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return CrudUtil.execute(
                "DELETE FROM appointment WHERE appointment_id=?",
                id
        );
    }

    @Override
    public Appointment search(String id) throws SQLException {

        ResultSet rs = CrudUtil.execute(
                "SELECT * FROM appointment WHERE appointment_id= ?",
                id
        );

        if(rs.next()){
            return new Appointment(

                    rs.getString("appointment_id"),
                    rs.getString("patient_id"),
                    rs.getString("doctor_id"),
                    rs.getString("receptionist_id"),
                    rs.getString("date"),
                    rs.getString("time"),
                    rs.getString("status"),
                    rs.getString("is_Paid")

            );


        }
        return null;
    }

    @Override
    public List<Appointment> getAll() throws SQLException {


        ResultSet rs = CrudUtil.execute(
                "SELECT * FROM appointment ORDER BY appointment_id DESC"
        );

        ArrayList<Appointment> appointmentList = new ArrayList<>();

        while (rs.next()) {
            Appointment appointment = new Appointment(
                    rs.getString("appointment_id"),
                    rs.getString("patient_id"),
                    rs.getString("doctor_id") ,
                    rs.getString("receptionist_id"),
                    rs.getString("date"),
                    rs.getString("time"),
                    rs.getString("status"),
                    rs.getString("is_paid")
            );

            appointmentList.add(appointment);


        }
        return appointmentList;
    }

    @Override
    public List<String> getAllPatientIds() throws SQLException {

        ResultSet rs = CrudUtil.execute(
                "SELECT DISTINCT patient_id FROM appointment"
        );
        List<String> ids = new ArrayList<>();


        while (rs.next()) {
            ids.add(rs.getString("patient_id"));
        }
        return ids;
    }

    @Override
    public List<Appointment> getAppointmentsByPatientId(String patientId) throws SQLException {



        ResultSet rs = CrudUtil.execute(
                "SELECT appointment_id, patient_id, is_Paid FROM appointment WHERE patient_id= ? AND date = CURDATE()",
                patientId
        );
        List<Appointment> list = new ArrayList<>();

        while (rs.next()){
            list.add(new Appointment(
                    rs.getString("appointment_id"),
                    rs.getString("patient_id"),
                    null,
                    null,
                    null,
                    null,
                    null,
                    rs.getString("is_paid")
            ));
        }
        return list;
    }

    @Override
    public List<Appointment> getStatusByPatientId(String patientId) throws SQLException {


        ResultSet rs = CrudUtil.execute(
                "SELECT appointment_id, patient_id, status FROM appointment WHERE patient_id= ? AND date = CURDATE()",
                patientId
        );
        List<Appointment> list = new ArrayList<>();

        while (rs.next()){
            list.add(new Appointment(
                    rs.getString("appointment_id"),
                    rs.getString("patient_id"),
                    null,
                    null,
                    null,
                    null,
                    rs.getString("status"),
                    null

            ));
        }
        return list;

    }

    @Override
    public boolean updatePaymentStatus(String appointmentId) throws SQLException {
        return CrudUtil.execute("UPDATE appointment SET is_paid='YES' WHERE appointment_id=?",
                appointmentId
        );
    }
}
