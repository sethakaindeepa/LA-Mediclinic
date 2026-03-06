package lk.ijse.mediclinic.dto;

public class AvailabilityDTO {

    private String doctor_id;
    private String name;
    private String speciality;
    private String availability_status;

    public AvailabilityDTO(){}

    public AvailabilityDTO(String name, String speciality, String availability_status) {
        this.name = name;
        this.speciality = speciality;
        this.availability_status = availability_status;
    }

    public AvailabilityDTO(String doctor_id, String name, String speciality, String availability_status) {
        this.doctor_id = doctor_id;
        this.name = name;
        this.speciality = speciality;
        this.availability_status = availability_status;
    }

    public String getDoctor_id() {
        return doctor_id;
    }
    public void setDoctor_id(String doctor_id) {
        this.doctor_id = doctor_id;
    }
    public String getName() {
        return name;
    }
    public void setName(String doctor_name) {
        this.name = name;
    }
    public String getSpeciality() {
        return speciality;
    }
    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }
    public String getAvailability_status() {
        return availability_status;
    }
    public void setAvailability_status(String availability_status) {
        this.availability_status = availability_status;
    }

    @Override
    public String toString() {
        return "AvailabilityDTO{" + "doc_id=" + doctor_id + "doc_name=" + name + "speciality=" + speciality + "status=" + availability_status + '}';
    }
}
