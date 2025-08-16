package com.example.poolmaintenance.Controller;

import com.example.poolmaintenance.Api.ApiResponse;
import com.example.poolmaintenance.Model.CompanyPricing;
import com.example.poolmaintenance.Repository.CompanyPricingRepository;
import com.example.poolmaintenance.Service.CompanyPricingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/companyPricing")
@RequiredArgsConstructor
public class CompanyPricingController {

    private final CompanyPricingService companyPricingService;

    @GetMapping("/get")
    public ResponseEntity<?> getCompanyPricing(){
        return ResponseEntity.status(200).body(companyPricingService.getAllCompanyPricing());
    }
    @PostMapping("/add/{companyId}")
    public ResponseEntity<?> addCompanyPricing(@PathVariable Integer companyId,@Valid @RequestBody CompanyPricing companyPricing){
        companyPricingService.addCompanyPricing(companyId, companyPricing);
        return ResponseEntity.status(200).body(new ApiResponse("done"));
    }
    @PutMapping("/up/{id}")
    public ResponseEntity<?> upCompanyPricing (@PathVariable Integer id,@Valid @RequestBody CompanyPricing companyPricing){
        companyPricingService.upCompanyPricing(id, companyPricing);
        return ResponseEntity.status(200).body(new ApiResponse("done"));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCompanyPricing(@PathVariable Integer id){
        companyPricingService.deleteCompanyPricing(id);
        return ResponseEntity.status(200).body(new ApiResponse("deleted"));
    }
    @GetMapping("/get/{companyId}")
    public ResponseEntity<?> getByCompanyId(@PathVariable Integer companyId){
        return ResponseEntity.status(200).body(companyPricingService.getByCompanyId(companyId));
    }

}
