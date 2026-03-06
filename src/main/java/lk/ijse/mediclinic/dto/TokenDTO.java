package lk.ijse.mediclinic.dto;

public class TokenDTO {
    private String token_id;
    private String token_number;
    private String appointment_id;

    public TokenDTO(){}

    public TokenDTO(String token_number, String appointment_id) {
        this.token_number = token_number;
        this.appointment_id = appointment_id;
    }

    public TokenDTO(String token_id, String token_number, String appointment_id) {
        this.token_id = token_id;
        this.token_number = token_number;
        this.appointment_id = appointment_id;
    }

    public String getToken_id() {
        return token_id;
    }

    public void setToken_id(String token_id) {
        this.token_id = token_id;
    }

    public String getToken_number() {
        return token_number;
    }

    public void setToken_number(String token_number) {
        this.token_number = token_number;
    }

    public String getAppointment_id() {
        return appointment_id;
    }

    public void setAppointment_id(String appointment_id) {
        this.appointment_id = appointment_id;
    }

    @Override
    public String toString() {
        return "RoomDTO{" + "token_id=" + token_id + ", token_number=" + token_number  + ", appointment_id=" + appointment_id + '}';
    }
}
