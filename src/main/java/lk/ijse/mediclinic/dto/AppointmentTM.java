package lk.ijse.mediclinic.dto;

import javafx.beans.property.SimpleStringProperty;

public class AppointmentTM {
    private final SimpleStringProperty appointmentId;
    private final SimpleStringProperty patientId;
    private final SimpleStringProperty isPaid;

    public AppointmentTM(String appointmentId, String patientId, String isPaid) {
        this.appointmentId = new SimpleStringProperty(appointmentId);
        this.patientId = new SimpleStringProperty(patientId);
        this.isPaid = new SimpleStringProperty(isPaid);
    }

    public String getAppointmentId() { return appointmentId.get(); }
    public String getPatientId() { return patientId.get(); }
    public String getIsPaid() { return isPaid.get(); }
}
