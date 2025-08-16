package com.example.poolmaintenance.Repository;

import com.example.poolmaintenance.Model.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanyRepository extends JpaRepository<Company,Integer> {
    Company findCompaniesById(Integer id);

    @Query("select c from Company  c where c.location=?1")
    List<Company> giveListByLocation(String Location);


}
