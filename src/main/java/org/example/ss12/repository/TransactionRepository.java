package org.example.ss12.repository;

import org.example.ss12.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findBySupplyId(Long supplyId);
}
