package com.eventPlatform.user_service.repositories;

import com.eventPlatform.user_service.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
}
