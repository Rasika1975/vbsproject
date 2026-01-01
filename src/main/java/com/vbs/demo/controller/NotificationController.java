package com.vbs.demo.controller;

import com.vbs.demo.models.Notification;
import com.vbs.demo.models.User;
import com.vbs.demo.repositories.NotificationRepo;
import com.vbs.demo.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class NotificationController {

    @Autowired
    NotificationRepo notificationRepo;

    @Autowired
    UserRepo userRepo;


    @PostMapping("/send-notification/{userId}/admin/{adminId}")
    public String sendNotification(@PathVariable int userId, @PathVariable int adminId, @RequestBody String message) {
        try {

            User user = userRepo.findById(userId).orElse(null);
            if (user == null) {
                return "User not found";
            }


            Notification notification = new Notification();
            notification.setUserId(userId);
            notification.setMessage(message);
            notification.setIsRead(false);

            notificationRepo.save(notification);
            return "Notification sent successfully to user " + user.getUsername();
        } catch (Exception e) {
            return "Error sending notification: " + e.getMessage();
        }
    }


    @GetMapping("/notifications/{userId}")
    public List<Notification> getUserNotifications(@PathVariable int userId) {
        return notificationRepo.findByUserId(userId);
    }


    @GetMapping("/notifications/unread/{userId}")
    public List<Notification> getUnreadNotifications(@PathVariable int userId) {
        return notificationRepo.findByUserIdAndIsReadFalse(userId);
    }


    @PutMapping("/notifications/{notificationId}/read")
    public String markAsRead(@PathVariable int notificationId) {
        Notification notification = notificationRepo.findById(notificationId).orElse(null);
        if (notification == null) {
            return "Notification not found";
        }

        notification.setIsRead(true);
        notificationRepo.save(notification);
        return "Notification marked as read";
    }


    @PutMapping("/notifications/user/{userId}/read-all")
    public String markAllAsRead(@PathVariable int userId) {
        List<Notification> notifications = notificationRepo.findByUserIdAndIsReadFalse(userId);
        for (Notification notification : notifications) {
            notification.setIsRead(true);
            notificationRepo.save(notification);
        }
        return "All notifications marked as read";
    }


    @GetMapping("/notifications/unread-count/{userId}")
    public long getUnreadNotificationCount(@PathVariable int userId) {
        return notificationRepo.countByUserIdAndIsReadFalse(userId);
    }


    @DeleteMapping("/notifications/{notificationId}")
    public String deleteNotification(@PathVariable int notificationId) {
        if (!notificationRepo.existsById(notificationId)) {
            return "Notification not found";
        }

        notificationRepo.deleteById(notificationId);
        return "Notification deleted successfully";
    }
}