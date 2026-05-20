package com.example.ss5_p2.service;

import com.example.ss5_p2.model.entity.Book;
import com.example.ss5_p2.model.entity.Loan;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IBookService {

    Page<Book> getAll(int page, int limit, String author);

    Book save(Book book);

    Book updateQuantity(Long id, Integer quantity);

    void delete(Long id);

    List<Loan> getLoansByBook(Long bookId);

}