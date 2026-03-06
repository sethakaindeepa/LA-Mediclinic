package lk.ijse.mediclinic.dto;

public class AppointmentDTO {
    private String appId;
    private String patId;
    private String docId;
    private String recId;
    private String date;
    private String time;
    private String status;
    private String isPaid;

    public AppointmentDTO(){

    }

    public AppointmentDTO(String patId, String docId, String recId, String date, String time, String status, String isPaid) {
        this.patId = patId;
        this.docId = docId;
        this.recId = recId;
        this.date = date;
        this.time = time;
        this.status = status;
        this.isPaid = isPaid;
    }

    public AppointmentDTO(String appId, String patId, String docId, String recId, String date, String time, String status,String isPaid) {
        this.appId = appId;
        this.patId = patId;
        this.docId = docId;
        this.recId = recId;
        this.date = date;
        this.time = time;
        this.status = status;
        this.isPaid = isPaid;
    }

    public String getPatId() {
        return patId;
    }
    public void setPatId(String patId) {
        this.patId = patId;
    }

    public String getAppId() {
        return appId;

    }
    public void setAppId(String appId) {
        this.appId = appId;
    }
    public String getDocId() {
        return docId;
    }

    public void setDocId(String docId) {
        this.docId = docId;
    }

    public String getRecId() {
        return recId;
    }

    public void setRecId(String recId) {
        this.recId = recId;
    }

    public String getDate() {
        return date;
    }
    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getIsPaid() {
        return isPaid;
    }

    public void setIsPaid(String isPaid) {
        this.isPaid = isPaid;
    }
    @Override
    public String toString() {
        return "AppointmentDTO{" + "appointmentId=" +appId+ "patientId" +patId+ "doctorId"+docId+ "recId"+recId+ "date"+date+ "time" +time+"status" +status+ "isPaid"+isPaid+ "}" +'}';
    }
}
