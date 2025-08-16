package com.example.poolmaintenance.Controller;

import com.example.poolmaintenance.Api.ApiResponse;
import com.example.poolmaintenance.Model.PoolDetails;
import com.example.poolmaintenance.Service.PoolDetailsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/poolDetails")
@RequiredArgsConstructor
public class PoolDetailsController {

    private final PoolDetailsService poolDetailsService;
    @GetMapping("/get")
    public ResponseEntity<?> getPoolDetails(){
        return ResponseEntity.status(200).body(poolDetailsService.getAllPoolDetails());
    }
    @PostMapping("/add/{userId}")
    public ResponseEntity<?> addPoolDetails(@PathVariable Integer userId,@Valid @RequestBody PoolDetails poolDetails ){
       poolDetails.setUserId(userId);
        poolDetailsService.addPoolDetails(poolDetails);
        return ResponseEntity.status(200).body(new ApiResponse("done"));
    }
    @PutMapping("/up/{id}")
    public ResponseEntity<?> upPoolDetails(@PathVariable Integer id , @Valid @RequestBody PoolDetails poolDetails){
        poolDetailsService.upPoolDetails(id, poolDetails);
        return ResponseEntity.status(200).body(new ApiResponse("done"));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePoolDetails(@PathVariable Integer id){
        poolDetailsService.deletePoolDetails(id);
        return ResponseEntity.status(200).body(new ApiResponse("done"));
    }

    @GetMapping("/get/waterCondition/{waterCondition}")
    public ResponseEntity<?> getByWaterCondition(@PathVariable String waterCondition){
        return ResponseEntity.status(200).body(poolDetailsService.getByWaterCondition(waterCondition));
    }

}
