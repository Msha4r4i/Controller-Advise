package com.example.poolmaintenance.Controller;

import com.example.poolmaintenance.Api.ApiResponse;
import com.example.poolmaintenance.Model.Company;
import com.example.poolmaintenance.Service.CompanyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/company")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;
    @GetMapping("/get")
    public ResponseEntity<?> getCompany(){
        return ResponseEntity.status(200).body(companyService.getAllCompany());
    }
    @PostMapping("/add")
    public ResponseEntity<?> addCompany(@Valid @RequestBody Company company){
        companyService.addCompany(company);
        return ResponseEntity.status(200).body(new ApiResponse("done"));
    }
    @PutMapping("/up/{id}")
    public ResponseEntity<?> upCompany(@PathVariable Integer id, @Valid @RequestBody Company company){
        companyService.upCompany(id, company);
        return ResponseEntity.status(200).body(new ApiResponse("done"));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCompany(@PathVariable Integer id){
        companyService.deleteCompany(id);
        return ResponseEntity.status(200).body(new ApiResponse("deleted"));
    }

    @GetMapping("/get/{location}")
    public ResponseEntity<?> getCompaniesByLocation(@PathVariable String location){
        return ResponseEntity.status(200).body(companyService.getCompaniesByLocation(location));
    }

}
