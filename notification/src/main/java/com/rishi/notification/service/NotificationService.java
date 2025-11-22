package com.rishi.notification.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rishi.notification.model.Notification;
import com.rishi.notification.repository.NotificationRepository;

@Service
public class NotificationService {

    @Autowired
    NotificationRepository notificationRepository;

    public List<Notification> getAllNotifications()
    {
        return notificationRepository.findAll();
    }

    public void saveNotfcn(Notification ntc)
    {
        if(ntc !=null)
        {
            notificationRepository.save(ntc);
        }
    }

}
