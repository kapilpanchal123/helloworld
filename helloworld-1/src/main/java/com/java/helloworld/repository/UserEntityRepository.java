package com.java.helloworld.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.java.helloworld.entity.UserEntity;

public interface UserEntityRepository extends JpaRepository<UserEntity, Long> {

}
