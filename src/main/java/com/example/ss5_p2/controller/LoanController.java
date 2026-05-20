package com.example.ss5_p2.controller;

import com.example.ss5_p2.model.dto.ApiDataResponse;
import com.example.ss5_p2.model.entity.Loan;
import com.example.ss5_p2.service.ILoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loans")
@RequiredArgsConstructor
public class LoanController {

    private final ILoanService loanService;

    @PostMapping
    public ApiDataResponse<Loan> create(@RequestBody Loan loan) {

        return ApiDataResponse.<Loan>builder()
                .success(true)
                .message("Created")
                .status(HttpStatus.CREATED)
                .data(loanService.createLoan(loan))
                .build();
    }

    @PatchMapping("/{id}/return")
    public ApiDataResponse<Loan> returnBook(@PathVariable Long id) {

        return ApiDataResponse.<Loan>builder()
                .success(true)
                .message("Returned")
                .status(HttpStatus.OK)
                .data(loanService.returnBook(id))
                .build();
    }
}