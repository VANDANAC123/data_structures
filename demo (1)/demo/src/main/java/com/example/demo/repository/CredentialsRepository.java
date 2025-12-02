package com.example.demo.repository;

import com.example.demo.Entity.AdminCred;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CredentialsRepository  extends JpaRepository<AdminCred, Integer> {

}
