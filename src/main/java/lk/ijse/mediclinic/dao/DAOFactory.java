package lk.ijse.mediclinic.dao;

import lk.ijse.mediclinic.dao.custom.impl.*;

public class DAOFactory {
      private static DAOFactory instance;
      private DAOFactory(){}
      public static DAOFactory getInstance(){
             return instance == null ? instance = new DAOFactory() : instance;
      }

      public enum DAOTypes{
             APPOINTMENT,
             AVAILABILITY,
             NOTIFICATION,
             PATIENT,
             ROOM,
             TOKEN,
             QUERY,
             PAYMENT,
             USER
      }

      public SuperDAO getDAO(DAOTypes daoType){
          switch (daoType){
              case APPOINTMENT:
                  return new AppointmentDAOImpl();
              case AVAILABILITY:
                  return new AvailabilityDAOImpl();
              case NOTIFICATION:
                  return new NotificationDAOImpl();
              case PATIENT:
                    return new PatientDAOImpl();
              case ROOM:
                    return new RoomDAOImpl();
              case TOKEN:
                    return new TokenDAOImpl();
              case QUERY:
                    return new QueryDAOImpl();
              case PAYMENT:
                    return new PaymentDAOImpl();
              case USER:
                    return new UserDAOImpl();
              default:
                    return null;
          }
      }
}
