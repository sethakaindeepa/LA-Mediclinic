package lk.ijse.mediclinic.entity;

public class Notification {
    private String notification_id;
    private String patient_id;
    private String message;

    public Notification(){}

    public Notification(String patient_id,String message){
        this.patient_id = patient_id;
        this.message = message;
    }

    public Notification(String notification_id,String patient_id,String message){
        this.notification_id = notification_id;
        this.patient_id = patient_id;
        this.message = message;
    }
    public String getNotificationId(){
        return notification_id;
    }
    public void setNotificationId(){
        this.notification_id = notification_id;
    }

    public String getPatientId(){
        return patient_id;
    }

    public void setPatientId(){
        this.patient_id = patient_id;
    }

    public String getMessage(){
        return message;
    }

    public void setMessage(){
        this.message = message;
    }

    public String toString(){
        return "NotificationDTO{" + "notification_id" + notification_id + ",patient_id" +patient_id + ",message" + message + "}";
    }
}
