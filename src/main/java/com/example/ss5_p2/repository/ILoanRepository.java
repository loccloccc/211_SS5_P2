package com.example.ss5_p2.repository;

import com.example.ss5_p2.model.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ILoanRepository extends JpaRepository<Loan, Long> {

    List<Loan> findByBookId(Long bookId);

}