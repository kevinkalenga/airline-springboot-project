package com.phegon.PhegonAirline.repo;

import com.phegon.PhegonAirline.entities.EmailNotification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailNotificationRepo extends JpaRepository<EmailNotification, Long> {
}
