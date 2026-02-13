package com.example.study.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.study.model.User;

public interface UserDao extends JpaRepository<User,Integer>{
User findByEmail(String email);
}
