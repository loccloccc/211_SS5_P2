package com.example.ss5_p2.service.Impl;

import com.example.ss5_p2.model.entity.Book;
import com.example.ss5_p2.model.entity.Loan;
import com.example.ss5_p2.repository.IBookRepository;
import com.example.ss5_p2.repository.ILoanRepository;
import com.example.ss5_p2.service.ILoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements ILoanService {

    private final ILoanRepository loanRepository;
    private final IBookRepository bookRepository;

    @Override
    public Loan createLoan(Loan loan) {

        Book book = bookRepository.findById(loan.getBook().getId())
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (book.getQuantity() <= 0) {
            throw new RuntimeException("Book out of stock");
        }

        book.setQuantity(book.getQuantity() - 1);

        bookRepository.save(book);

        loan.setBorrowDate(LocalDate.now());

        return loanRepository.save(loan);
    }

    @Override
    public Loan returnBook(Long loanId) {

        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        loan.setReturnDate(LocalDate.now());

        Book book = loan.getBook();

        book.setQuantity(book.getQuantity() + 1);

        bookRepository.save(book);

        return loanRepository.save(loan);
    }
}