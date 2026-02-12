package org.example;

import Loose.EmailNotificationService;
import Loose.NotificationService;
import Loose.SMSNotificationService;
import tight1.UserService;

public class AppMain {
    public static void main(String[] args){
        //Tight
        UserService userService = new UserService();
        userService.notifyUser("Order Placed.");

        //Loose
        NotificationService emailService = new EmailNotificationService();
        NotificationService smsService = new SMSNotificationService();
        Loose.UserService userServiceLoose = new Loose.UserService(smsService);
        userServiceLoose.notifyUser("Order Processed.");
    }
}
