package lk.ijse.mediclinic.bo.custom;

import lk.ijse.mediclinic.bo.custom.impl.*;

public class BOFactory {
     private static BOFactory instance;
     private BOFactory(){}
     public static BOFactory getInstance(){
           return instance==null?instance=new BOFactory():instance;
     }

     public enum BOTypes{
       APPOINTMENT,
       AVAILABILITY,
       NOTIFICATION,
       PATIENT,
       PAYMENT,
       ROOM,
       TOKEN,
       USER
     }

     public SuperBO getBO(BOTypes boType){
         switch (boType){
             case APPOINTMENT:
                 return new AppointmentBOImpl();
             case AVAILABILITY:
                 return new AvailabilityBOImpl();
             case NOTIFICATION:
                 return new NotificationBOImpl();
             case PATIENT:
                 return new PatientBOImpl();
             case PAYMENT:
                 return new PaymentBOImpl();
             case ROOM:
                 return new RoomBOImpl();
             case TOKEN:
                 return new TokenBOImpl();
             case USER:
                 return  new UserBOImpl();
             default:
                 return null;
         }
     }
}
