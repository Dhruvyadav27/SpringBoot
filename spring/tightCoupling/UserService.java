package spring.tightCoupling;

public class UserService {
    notificationService notification= new notificationService();
    public void NotifyUser(String message){
          notification.send("hello dhruv");
    }
}
