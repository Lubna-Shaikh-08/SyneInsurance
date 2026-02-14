package com.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.entity.NotificationEntity;

public interface NotificationRepository extends JpaRepository<NotificationEntity, Long>{
	

}
