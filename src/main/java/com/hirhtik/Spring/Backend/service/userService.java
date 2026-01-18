package com.hirhtik.Spring.Backend.service;

import com.hirhtik.Spring.Backend.entity.Transsactions;
import com.hirhtik.Spring.Backend.entity.User;
import com.hirhtik.Spring.Backend.repository.TransactionRepo;
import com.hirhtik.Spring.Backend.repository.UserRepository;
import jakarta.persistence.PrimaryKeyJoinColumn;
import org.hibernate.Transaction;
import org.hibernate.boot.jaxb.SourceType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class userService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private TransactionRepo transRepo;

    private Transaction transaction;
    private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);

    public User saveUser(User user) {
        System.out.print("service");
        return repo.save(user) ;

    }

    public List<User> getRole() {
        System.out.print("role service");
        return Collections.singletonList(repo.findByUsername("shashsdawn"));
    }

    public Transsactions saveTransaction(Transsactions transsactions) {
        return transRepo.save(transsactions);
    }

    public List<Transsactions> setTransData() {
        return transRepo.findAll();
    }
}
