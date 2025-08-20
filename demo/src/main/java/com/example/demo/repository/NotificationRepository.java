package com.example.demo.repository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findAll();

    Object findById(Long id);

    Notification save(Notification notification);

    void delete(Notification notification);
}
