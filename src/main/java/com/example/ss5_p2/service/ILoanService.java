package com.example.ss5_p2.service;

import com.example.ss5_p2.model.entity.Loan;

public interface ILoanService {

    Loan createLoan(Loan loan);

    Loan returnBook(Long loanId);

}