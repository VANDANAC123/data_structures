package com.example.demo.service;

import com.example.demo.Entity.AdminCred;
import com.example.demo.Entity.Employee;
import com.example.demo.dto.Credentials;
import com.example.demo.repository.CredentialsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class LoginCredService {

    @Autowired
    CredentialsRepository credentialsRepository;

    public String createLoginCredentials(Credentials credentials) {
        AdminCred cred= new AdminCred();
        cred.setAddress(credentials.getAddress());
        cred.setEmail(credentials.getEmail());
        cred.setUsername(credentials.getUsername());
        cred.setPassword(credentials.getPassword());
        cred.setPhoneNumber(credentials.getPhoneNumber());
        credentialsRepository.save(cred);
        return "Credentials created successfully";
    }

    public List<Credentials> getAllCred() {
        List<AdminCred> credList = credentialsRepository.findAll();
        List<Credentials> credList1= new ArrayList<>() ;
        if (credList.isEmpty()) {
            return (List<Credentials>) new RuntimeException(" User does not exits");
        }
        else {
            credList.forEach(
                    cred -> {
                        Credentials credentials = new Credentials();
                        credentials.setUsername(cred.getUsername());
                        credentials.setPassword(cred.getPassword());
                        credentials.setEmail(cred.getEmail());
                        credentials.setAddress(cred.getAddress());
                        credentials.setPhoneNumber(cred.getPhoneNumber());
                        credList1.add(credentials);
                    }
            );
        }

        return credList1;
    }
}
