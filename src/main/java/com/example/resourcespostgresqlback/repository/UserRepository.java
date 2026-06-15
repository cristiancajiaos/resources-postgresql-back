package com.example.resourcespostgresqlback.repository;

import com.example.resourcespostgresqlback.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}
