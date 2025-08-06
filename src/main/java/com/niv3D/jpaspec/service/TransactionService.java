package com.niv3D.jpaspec.service;

import com.niv3D.jpaspec.entity.Transaction;
import com.niv3D.jpaspec.repository.TransactionRepository;
import com.niv3D.jpaspec.specification.SpecificationBuilder;
import com.niv3D.jpaspec.specification.TransactionSpecificationBuilder;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@AllArgsConstructor
@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public List<Transaction> findAll() {
        TransactionSpecificationBuilder specBuilder = new TransactionSpecificationBuilder();
        Specification<Transaction> build = specBuilder.in(List.of()).build();
        return transactionRepository.findAll(build);
    }
}
