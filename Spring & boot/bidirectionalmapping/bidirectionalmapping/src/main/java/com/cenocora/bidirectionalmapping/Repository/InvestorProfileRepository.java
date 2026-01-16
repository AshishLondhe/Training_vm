package com.cenocora.bidirectionalmapping.Repository;

import com.cenocora.bidirectionalmapping.model.InvestorProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InvestorProfileRepository extends JpaRepository<InvestorProfile, Integer> {
}
