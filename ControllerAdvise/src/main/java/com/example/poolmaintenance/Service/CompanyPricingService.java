package com.example.poolmaintenance.Service;

import com.example.poolmaintenance.Api.ApiException;
import com.example.poolmaintenance.Model.Company;
import com.example.poolmaintenance.Model.CompanyPricing;
import com.example.poolmaintenance.Repository.CompanyPricingRepository;
import com.example.poolmaintenance.Repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyPricingService {

    private final CompanyPricingRepository companyPricingRepository;
    private final CompanyRepository companyRepository;

    public List<?> getAllCompanyPricing(){
        return companyPricingRepository.findAll();
    }

    public void addCompanyPricing(Integer companyId, CompanyPricing companyPricing){
        Company company = companyRepository.findCompaniesById(companyId);
        if (company == null){
            throw new ApiException("companyId not found");
        }
        CompanyPricing companyPricing1 = companyPricingRepository.findCompanyPricingByCompanyId(companyId);
        if (companyPricing1 != null){
            throw new ApiException("Pricing already exists for this company");
        }
        companyPricing.setCompanyId(companyId);
        companyPricingRepository.save(companyPricing);
    }

    public void upCompanyPricing(Integer id , CompanyPricing companyPricing){
        CompanyPricing oldCompanyPricing = companyPricingRepository.findCompanyPricingById(id);
        if (oldCompanyPricing == null){
            throw new ApiException("CompanyPricing not found");
        }
        oldCompanyPricing.setCompanyId(companyPricing.getCompanyId());
        oldCompanyPricing.setLargePrice(companyPricing.getLargePrice());
        oldCompanyPricing.setMediumPrice(companyPricing.getMediumPrice());
        oldCompanyPricing.setSmallPrice(companyPricing.getSmallPrice());
        oldCompanyPricing.setFilterFee(companyPricing.getFilterFee());
        oldCompanyPricing.setCleaningFee(companyPricing.getCleaningFee());
        companyPricingRepository.save(oldCompanyPricing);
    }

    public void deleteCompanyPricing(Integer id){
        CompanyPricing companyPricing = companyPricingRepository.findCompanyPricingById(id);
        if (companyPricing == null){
            throw new ApiException("CompanyPricing not found");
        }
        companyPricingRepository.delete(companyPricing);
    }

    public CompanyPricing getByCompanyId(Integer companyId){
        CompanyPricing companyPricing = companyPricingRepository.findCompanyPricingByCompanyId(companyId);
        if (companyPricing == null) {
            throw new ApiException("companyId not found");
        }
        return companyPricing;
    }
}
