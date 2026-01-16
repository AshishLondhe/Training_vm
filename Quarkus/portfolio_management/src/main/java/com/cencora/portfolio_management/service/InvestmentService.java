package com.cencora.portfolio_management.service;



import com.cencora.portfolio_management.model.Investment;
import com.cencora.portfolio_management.model.Type;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface InvestmentService {

    // --- Basic CRUD ---
    List<Investment> findAllInvestments();
    Optional<Investment> findInvestmentById(String id);
    Investment saveInvestment(Investment investment);
    void deleteInvestmentById(String id);
    void deleteInvestment(Investment investment);
    void deleteInvestments(List<Investment> investments);
    void orderByDate();
    void updateById(String id, Type type, String description,
                    LocalDate date, Double buyingPrice, Double currentPrice);
    List<Investment> getTopInvestmentsByType();
}

