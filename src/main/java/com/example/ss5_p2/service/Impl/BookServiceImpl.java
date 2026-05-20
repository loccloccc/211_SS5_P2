package com.example.ss5_p2.service.Impl;

import com.example.ss5_p2.model.entity.Book;
import com.example.ss5_p2.model.entity.Loan;
import com.example.ss5_p2.repository.IBookRepository;
import com.example.ss5_p2.repository.ILoanRepository;
import com.example.ss5_p2.service.IBookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements IBookService {

    private final IBookRepository bookRepository;
    private final ILoanRepository loanRepository;

    @Override
    public Page<Book> getAll(int page, int limit, String author) {

        Pageable pageable = PageRequest.of(page - 1, limit);

        if (author != null && !author.isEmpty()) {
            return bookRepository.findByAuthorContainingIgnoreCase(author, pageable);
        }

        return bookRepository.findAll(pageable);
    }

    @Override
    public Book save(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public Book updateQuantity(Long id, Integer quantity) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        book.setQuantity(quantity);

        return bookRepository.save(book);
    }

    @Override
    public void delete(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        bookRepository.delete(book);
    }

    @Override
    public List<Loan> getLoansByBook(Long bookId) {

        return loanRepository.findByBookId(bookId);
    }
}