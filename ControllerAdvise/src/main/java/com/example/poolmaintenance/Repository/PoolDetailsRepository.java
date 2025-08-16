package com.example.poolmaintenance.Repository;

import com.example.poolmaintenance.Model.PoolDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PoolDetailsRepository extends JpaRepository<PoolDetails,Integer> {

    PoolDetails findPoolDetailsById(Integer id);

    PoolDetails findPoolDetailsByUserId(Integer userId);

    @Query("select p from  PoolDetails p where p.waterCondition=?1")
    List<PoolDetails> giveListWaterCondition(String waterCondition);

}
