package com.example.poolmaintenance.Service;

import com.example.poolmaintenance.Api.ApiException;
import com.example.poolmaintenance.Model.Comment;
import com.example.poolmaintenance.Model.Company;
import com.example.poolmaintenance.Repository.CommentRepository;
import com.example.poolmaintenance.Repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyService {

    private final CompanyRepository companyRepository;
    private final CommentRepository commentRepository;

    public List<Company> getAllCompany(){
       List<Company> companies = companyRepository.findAll();

       for (Company c : companies){
           List<Comment> comments = commentRepository.giveByListByCompanyId(c.getId());
           if (comments.isEmpty()){
               c.setAverageRating(0.0);
           } else {
               double total = 0;
               for (Comment com : comments){
                   total +=com.getRating();
               }
               double avg = total / comments.size();
               c.setAverageRating(avg);
           }
       }
       return companies;
    }


    public void addCompany(Company company){
        companyRepository.save(company);
    }

    public void upCompany(Integer id , Company company){
        Company oldCompany = companyRepository.findCompaniesById(id);
        if (oldCompany == null){
            throw new ApiException("Company not found");
        }
        oldCompany.setName(company.getName());
        oldCompany.setServices(company.getServices());
        oldCompany.setLocation(company.getLocation());
        oldCompany.setContactInfo(company.getContactInfo());
        companyRepository.save(oldCompany);
    }

    public void deleteCompany(Integer id){
        Company company = companyRepository.findCompaniesById(id);
        if (company == null){
            throw new ApiException("Company not found");
        }
        companyRepository.delete(company);
    }

    public List<Company> getCompaniesByLocation(String location){
        List<Company> companies = companyRepository.giveListByLocation(location);
        if (companies.isEmpty()){
            throw new ApiException("location not found");
        }
        return companies;
    }

}
