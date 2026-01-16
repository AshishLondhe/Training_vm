package com.cenocora.manytomany.Repository;


//import com.cenocora.onetomany.model.Investor;
import com.cenocora.manytomany.model.Investor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvestorRepository extends JpaRepository<Investor, Integer> {
}
