package com.cencora.portfolio_management.repository;

import com.cencora.portfolio_management.model.Investment;
import com.cencora.portfolio_management.model.Type;   // ✅ Correct import
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface InvestmentRepository extends JpaRepository<Investment, String> {

    List<Investment> findAllByOrderByDateAsc();

    @Modifying
    @Query("UPDATE Investment i SET i.type = :type, i.description = :description, " +
            "i.date = :date, i.buyingPrice = :buyingPrice, i.currentPrice = :currentPrice " +
            "WHERE i.id = :id")
    int updateInvestmentById(@Param("id") String id,
                             @Param("type") Type type,
                             @Param("description") String description,
                             @Param("date") LocalDate date,
                             @Param("buyingPrice") Double buyingPrice,
                             @Param("currentPrice") Double currentPrice);

    @Query("SELECT i FROM Investment i " +
            "WHERE (i.currentPrice - i.buyingPrice) = (" +
            "   SELECT MAX(i2.currentPrice - i2.buyingPrice) " +
            "   FROM Investment i2 WHERE i2.type = i.type" +
            ")")
    List<Investment> findTopInvestmentByType();
}
