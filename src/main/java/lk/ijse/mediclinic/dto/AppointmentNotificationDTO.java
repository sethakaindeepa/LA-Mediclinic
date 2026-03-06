package lk.ijse.mediclinic.dto;

import javafx.beans.property.SimpleStringProperty;

public class AppointmentNotificationDTO {
    private String appointmentId;
    private String patientId;
    private String status;

    public AppointmentNotificationDTO(String appointment_id, String patient_id, String status) {
        this.appointmentId = appointment_id;
        this.patientId =patient_id;
        this.status = status;
    }

    public String getAppointmentId() {

        return appointmentId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getStatus() {
        return status;
    }
}
