package com.example.ss5_p2.controller;

import com.example.ss5_p2.model.dto.ApiDataResponse;
import com.example.ss5_p2.model.entity.Book;
import com.example.ss5_p2.model.entity.Loan;
import com.example.ss5_p2.service.IBookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final IBookService bookService;

    @GetMapping
    public ApiDataResponse<Page<Book>> getAll(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(required = false) String author
    ) {

        return ApiDataResponse.<Page<Book>>builder()
                .success(true)
                .message("Success")
                .status(HttpStatus.OK)
                .data(bookService.getAll(page, limit, author))
                .build();
    }

    @PostMapping
    public ApiDataResponse<Book> save(@RequestBody Book book) {

        return ApiDataResponse.<Book>builder()
                .success(true)
                .message("Created")
                .status(HttpStatus.CREATED)
                .data(bookService.save(book))
                .build();
    }

    @PatchMapping("/{id}/quantity")
    public ApiDataResponse<Book> updateQuantity(
            @PathVariable Long id,
            @RequestParam Integer quantity
    ) {

        return ApiDataResponse.<Book>builder()
                .success(true)
                .message("Updated")
                .status(HttpStatus.OK)
                .data(bookService.updateQuantity(id, quantity))
                .build();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        bookService.delete(id);
    }

    @GetMapping("/{id}/loans")
    public ApiDataResponse<List<Loan>> getLoans(@PathVariable Long id) {
        return ApiDataResponse.<List<Loan>>builder()
                .success(true)
                .message("Success")
                .status(HttpStatus.OK)
                .data(bookService.getLoansByBook(id))
                .build();
    }
}