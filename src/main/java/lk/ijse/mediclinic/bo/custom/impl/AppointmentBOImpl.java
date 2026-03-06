package lk.ijse.mediclinic.bo.custom.impl;

import lk.ijse.mediclinic.bo.custom.AppointmentBO;
import lk.ijse.mediclinic.dao.DAOFactory;
import lk.ijse.mediclinic.dao.custom.AppointmentDAO;
import lk.ijse.mediclinic.dto.AppointmentDTO;
import lk.ijse.mediclinic.dto.AppointmentNotificationDTO;
import lk.ijse.mediclinic.dto.AppointmentPaymentDTO;
import lk.ijse.mediclinic.dto.AppointmentTM;
import lk.ijse.mediclinic.entity.Appointment;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AppointmentBOImpl implements AppointmentBO {

    AppointmentDAO appointmentDAO = (AppointmentDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.APPOINTMENT);

    @Override
    public boolean saveAppointment(AppointmentDTO appointmentDTO) throws SQLException{
           return appointmentDAO.save(new Appointment(
                   appointmentDTO.getPatId(),
                   appointmentDTO.getDocId(),
                   appointmentDTO.getRecId(),
                   appointmentDTO.getDate(),
                   appointmentDTO.getTime(),
                   appointmentDTO.getStatus(),
                   appointmentDTO.getIsPaid()
           ));
    }

    @Override
    public boolean updateAppointment(AppointmentDTO appointmentDTO) throws SQLException{
        return appointmentDAO.update(new Appointment(
                appointmentDTO.getAppId(),
                appointmentDTO.getPatId(),
                appointmentDTO.getDocId(),
                appointmentDTO.getRecId(),
                appointmentDTO.getDate(),
                appointmentDTO.getTime(),
                appointmentDTO.getStatus(),
                appointmentDTO.getIsPaid()

        ));
    }

    @Override
    public boolean deleteAppointment(String id)throws SQLException{
        return appointmentDAO.delete(id);
    }

    @Override
    public AppointmentDTO searchAppointment(String id)throws SQLException{
        Appointment appointment = appointmentDAO.search(id);
        return new AppointmentDTO(
                appointment.getAppId(),
                appointment.getPatId(),
                appointment.getDocId(),
                appointment.getRecId(),
                appointment.getDate(),
                appointment.getTime(),
                appointment.getStatus(),
                appointment.getIsPaid()

        );
    }

    @Override
    public List<AppointmentDTO> getAllAppointments() throws SQLException{
        List<Appointment> appointments=appointmentDAO.getAll();
        List<AppointmentDTO> appointmentDTO = new ArrayList<>();
        for(Appointment appointment:appointments){
            appointmentDTO.add(new AppointmentDTO(
                    appointment.getAppId(),
                    appointment.getPatId(),
                    appointment.getDocId(),
                    appointment.getRecId(),
                    appointment.getDate(),
                    appointment.getTime(),
                    appointment.getStatus(),
                    appointment.getIsPaid()
            ));
        }
        return appointmentDTO;

    }

    @Override
    public List<String> getAllPatientIds()throws SQLException{
        return appointmentDAO.getAllPatientIds();
    }


    @Override
    public List<AppointmentPaymentDTO> getAppointmentsByPatientId(String id)throws SQLException{
        List<Appointment> entityList=appointmentDAO.getAppointmentsByPatientId(id);

        List<AppointmentPaymentDTO> dtoList = new ArrayList<>();

        for(Appointment appointment:entityList){
            dtoList.add(new AppointmentPaymentDTO(
                    appointment.getAppId(),
                    appointment.getPatId(),
                    appointment.getIsPaid()

            ));
        }
        return dtoList;
    }

    @Override
    public List<AppointmentNotificationDTO> getStatusByPatientId(String id)throws SQLException{
        List<Appointment> entityList=appointmentDAO.getStatusByPatientId(id);

        List<AppointmentNotificationDTO> dtoList = new ArrayList<>();

        for(Appointment appointment:entityList){
            dtoList.add(new AppointmentNotificationDTO(
                    appointment.getAppId(),
                    appointment.getPatId(),
                    appointment.getStatus()

            ));
        }
        return dtoList;
    }
}
