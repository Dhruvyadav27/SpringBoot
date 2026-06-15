package spring;

import spring.losecupling.EmailNotificationService;
import spring.losecupling.NotificationService;
import spring.tightCoupling.UserService;


public class AppMain {
    public static void main(String [] arg){
        //tightcupling
        UserService userservice= new UserService();
        userservice.NotifyUser("order placed!");

        //loose cupling
        NotificationService emailService = new EmailNotificationService();
        losecupling.UserService userserviceloose= new losecupling.UserService(emailService);
        userserviceloose.notifyUser("orderplaced");
    }
}
