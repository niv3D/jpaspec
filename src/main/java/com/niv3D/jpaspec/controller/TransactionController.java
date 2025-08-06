package com.niv3D.jpaspec.controller;

import com.niv3D.jpaspec.entity.Transaction;
import com.niv3D.jpaspec.service.TransactionService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController("/transactions")
@AllArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping()
    public List<Transaction> findAll(){
        return transactionService.findAll();
    }

}
