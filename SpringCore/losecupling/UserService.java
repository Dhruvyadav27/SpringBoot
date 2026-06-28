package spring.losecupling;

public class UserService {
    NotificationService notification;
    public UserService(NotificationService notification){
        this.notification=notification;
    }
    public void NotifyUser(String message){
          notification.send("hello dhruv");
    
}
    
}
