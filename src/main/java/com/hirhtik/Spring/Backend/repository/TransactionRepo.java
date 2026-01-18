package com.hirhtik.Spring.Backend.repository;

import com.hirhtik.Spring.Backend.entity.Transsactions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepo  extends JpaRepository<Transsactions,Integer> {

}
