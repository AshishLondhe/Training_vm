package com.cenocora.bidirectionalmapping.Repository;
import com.cenocora.bidirectionalmapping.model.Investor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InvestorRepository extends JpaRepository<Investor, Integer> {
}