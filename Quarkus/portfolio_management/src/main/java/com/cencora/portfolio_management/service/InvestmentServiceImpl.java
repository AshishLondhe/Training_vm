package com.cencora.portfolio_management.service;



import com.cencora.portfolio_management.model.Investment;
import com.cencora.portfolio_management.model.Type;
import com.cencora.portfolio_management.repository.InvestmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class InvestmentServiceImpl implements InvestmentService {

    @Autowired
    private InvestmentRepository investmentRepository;

    // --- Basic CRUD ---

    @Override
    public List<Investment> findAllInvestments() {
        return investmentRepository.findAll();
    }

    @Override
    public Optional<Investment> findInvestmentById(String id) {
        Optional<Investment> investment = investmentRepository.findById(id);
        investment.ifPresentOrElse(System.out::println,
                () -> System.out.println("Investment not found"));
        return investment;
    }

    @Override
    public Investment saveInvestment(Investment investment) {
        Investment saved = investmentRepository.save(investment);
        System.out.println("Investment saved: " + saved);
        return saved;
    }

    @Override
    public void deleteInvestmentById(String id) {
        investmentRepository.deleteById(id);
        System.out.println("Deleted investment with id: " + id);
    }

    @Override
    public void deleteInvestment(Investment investment) {
        investmentRepository.delete(investment);
        System.out.println("Deleted investment: " + investment);
    }

    @Override
    public void deleteInvestments(List<Investment> investments) {
        investmentRepository.deleteAll(investments);
        System.out.println("Deleted investments: " + investments.size());
    }

    @Override
    public void orderByDate() {
        List<Investment> investments = investmentRepository.findAllByOrderByDateAsc();
        investments.forEach(System.out::println);
    }

    public void updateById(String id, Type type, String description,
                           LocalDate date, Double buyingPrice, Double currentPrice){
        investmentRepository.updateInvestmentById(id, type, description, date, buyingPrice, currentPrice);
    }

    public List<Investment> getTopInvestmentsByType() {
        return investmentRepository.findTopInvestmentByType();
    }
}

