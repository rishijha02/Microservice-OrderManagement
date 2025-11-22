package com.rishi.notification.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rishi.notification.model.Notification;
import com.rishi.notification.service.NotificationService;

@RestController
public class NotificationController {

    @Autowired
    NotificationService notificationService;

    @GetMapping("/allNtc")
    public List<Notification> getAllNotifications()
        {
            return   notificationService.getAllNotifications();
        }
    

        @PostMapping("/saveNtc")
        public Notification saveNotification(Notification ntc)
        {
            if(ntc !=null)
            notificationService.saveNotfcn(ntc);

            return ntc;
        }

}
