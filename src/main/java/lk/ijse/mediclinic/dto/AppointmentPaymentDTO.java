package lk.ijse.mediclinic.dto;



public class AppointmentPaymentDTO {
    private String appointmentId;
    private String patientId;
    private String isPaid;

    public AppointmentPaymentDTO(String appointmentId, String patientId, String isPaid) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.isPaid =isPaid;
    }

    public String getAppointmentId() {
        return appointmentId;
    }
    public String getPatientId() {
        return patientId;
    }
    public String getIsPaid() {
        return isPaid;
    }
}
