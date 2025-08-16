package com.example.poolmaintenance.Service;

import com.example.poolmaintenance.Api.ApiException;
import com.example.poolmaintenance.Model.PoolDetails;
import com.example.poolmaintenance.Model.User;
import com.example.poolmaintenance.Repository.PoolDetailsRepository;
import com.example.poolmaintenance.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PoolDetailsService {
    private final PoolDetailsRepository poolDetailsRepository;
    private final UserRepository userRepository;

    public List<PoolDetails> getAllPoolDetails(){
        return poolDetailsRepository.findAll();
    }
    public void addPoolDetails(PoolDetails poolDetails){
        User user = userRepository.findUserById(poolDetails.getUserId());
        if (user == null) {
            throw new ApiException("User not found ");
        }
        poolDetailsRepository.save(poolDetails);
    }
    public void upPoolDetails(Integer id , PoolDetails poolDetails){
        PoolDetails oldPoolDetails = poolDetailsRepository.findPoolDetailsById(id);
        if (oldPoolDetails == null){
            throw new ApiException("PoolDetails not found");
        }
        oldPoolDetails.setNotes(poolDetails.getNotes());
        oldPoolDetails.setEquipmentCondition(poolDetails.getEquipmentCondition());
        oldPoolDetails.setWaterCondition(poolDetails.getWaterCondition());
        oldPoolDetails.setSpecialRequirements(poolDetails.getSpecialRequirements());
        poolDetailsRepository.save(oldPoolDetails);
    }
    public void deletePoolDetails(Integer id){
        PoolDetails poolDetails = poolDetailsRepository.findPoolDetailsById(id);
        if (poolDetails == null){
            throw new ApiException("PoolDetails not found");
        }
        poolDetailsRepository.delete(poolDetails);
    }

    public List<PoolDetails> getByWaterCondition(String waterCondition){
        List<PoolDetails> poolDetails = poolDetailsRepository.giveListWaterCondition(waterCondition);
        if (poolDetails.isEmpty()){
            throw new ApiException("waterCondition not found");
        }
        return poolDetails;
    }
}
