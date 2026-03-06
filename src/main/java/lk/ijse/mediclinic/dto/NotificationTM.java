package lk.ijse.mediclinic.dto;

import javafx.beans.property.SimpleStringProperty;

public class NotificationTM {
    private final SimpleStringProperty appointment_id;
    private final SimpleStringProperty patient_id;
    private final SimpleStringProperty status;

    public NotificationTM(String appointment_id, String patient_id, String status) {
        this.appointment_id = new SimpleStringProperty(appointment_id);
        this.patient_id = new SimpleStringProperty(patient_id);
        this.status = new SimpleStringProperty(status);
    }

    public String getAppointmentId() {
        return appointment_id.get();
    }

    public String getPatientId() {
        return patient_id.get();
    }

    public String getStatus() {
        return status.get();
    }
}
