package lk.ijse.mediclinic.dto;

public class RoomDTO {

    private String room_id;
    private String room_number;
    private String doctor_id;

    public RoomDTO(){}

    public RoomDTO(String room_number, String doctor_id) {
        this.room_number = room_number;
        this.doctor_id = doctor_id;
    }

    public RoomDTO(String room_id, String room_number, String doctor_id) {
        this.room_id = room_id;
        this.room_number = room_number;
        this.doctor_id = doctor_id;
    }

    public String getRoom_id() {
        return room_id;
    }

    public void setRoom_id(String room_id) {
        this.room_id = room_id;
    }

    public String getRoom_number() {
        return room_number;
    }

    public void setRoom_number(String room_number) {
        this.room_number = room_number;
    }

    public String getDoctor_id() {
        return doctor_id;
    }

    public void setDoctor_id(String doctor_id) {
        this.doctor_id = doctor_id;
    }

    @Override
    public String toString() {
        return "RoomDTO{" + "room_id=" + room_id + ", room_number=" + room_number  + ", doctor_id=" + doctor_id + '}';
    }
}
