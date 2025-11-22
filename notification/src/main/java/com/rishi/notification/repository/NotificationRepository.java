package com.rishi.notification.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.rishi.notification.model.Notification;

public interface NotificationRepository extends JpaRepository<Notification,String> {

}
