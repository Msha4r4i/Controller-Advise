package com.example.poolmaintenance.Repository;

import com.example.poolmaintenance.Model.CompanyPricing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyPricingRepository extends JpaRepository<CompanyPricing,Integer> {

    CompanyPricing findCompanyPricingById(Integer id);

    CompanyPricing findCompanyPricingByCompanyId(Integer companyId);
}
