package lk.ijse.mediclinic.dto;

import java.sql.Date;

public class PaymentDTO {
    private String payment_id;
    private String amount;
    private Date payment_date;
    private String appointment_id;

    public PaymentDTO(){}

    public PaymentDTO(String amount,Date payment_date,String appointment_id){
        this.amount = amount;
        this.payment_date = payment_date;
        this.appointment_id = appointment_id;
    }

    public PaymentDTO(String payment_id,String amount,Date payment_date,String appointment_id){
        this.payment_id = payment_id;
        this.amount = amount;
        this.payment_date = payment_date;
        this.appointment_id = appointment_id;
    }

    public String getPayment_id(){
        return payment_id;
    }

    public void setPayment_id(String payment_id){
        this.payment_id = payment_id;
    }

    public String getAmount(){
        return amount;
    }

    public void setAmount(String amount){
        this.amount = amount;
    }

    public Date getPayment_date(){
        return payment_date;
    }

    public void setPayment_date(Date payment_date){
        this.payment_date = payment_date;
    }

    public String getAppointment_id(){
        return appointment_id;
    }

    public void setAppointment_id(String appointment_id){
        this.appointment_id = appointment_id;
    }
}
