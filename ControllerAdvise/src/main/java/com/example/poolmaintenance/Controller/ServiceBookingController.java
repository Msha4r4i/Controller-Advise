package com.example.poolmaintenance.Controller;

import com.example.poolmaintenance.Api.ApiResponse;
import com.example.poolmaintenance.Model.ServiceBooking;
import com.example.poolmaintenance.Service.ServiceBookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/serviceBooking")
@RequiredArgsConstructor
public class ServiceBookingController {

    private final ServiceBookingService serviceBookingService;

    @GetMapping("/get")
    public ResponseEntity<?> getServiceBooking(){
        return ResponseEntity.status(200).body(serviceBookingService.getAllServiceBooking());
    }
    @PostMapping("/add/{userId}")
    public ResponseEntity<?> addServiceBooking(@PathVariable Integer userId ,@Valid @RequestBody ServiceBooking serviceBooking){
       serviceBooking.setUserId(userId);
        serviceBookingService.addServiceBooking(serviceBooking);
        return ResponseEntity.status(200).body(new ApiResponse("done"));
    }
    @PutMapping("/up/{id}/{userId}")
    public ResponseEntity<?> upServiceBooking(@PathVariable Integer id ,@PathVariable Integer userId ,@Valid @RequestBody ServiceBooking serviceBooking){
      serviceBooking.setUserId(userId);
        serviceBookingService.upServiceBooking(id, serviceBooking);
        return ResponseEntity.status(200).body(new ApiResponse("done"));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteServiceBooking(@PathVariable Integer id){
        serviceBookingService.deleteServiceBooking(id);
        return ResponseEntity.status(200).body(new ApiResponse("deleted"));
    }
    @PutMapping("/updateStatus/{id}/{status}")
    public ResponseEntity<?> updateBookingStatus(@PathVariable Integer id , @PathVariable String status){
        serviceBookingService.updateBookingStatus(id, status);
        return ResponseEntity.status(200).body(new ApiResponse("Booking status updated to" + status));
    }
    @GetMapping("/get/userId/companyId/{userId}/{companyId}")
    public ResponseEntity<?> getUserIdAndCompanyId(@PathVariable Integer userId , @PathVariable Integer companyId){
        return ResponseEntity.status(200).body(serviceBookingService.getUserIdAndCompanyId(userId, companyId));
    }

    @GetMapping("/get/preferredTime/{preferredTime}")
    public ResponseEntity<?> getByPreferredTime(@PathVariable String preferredTime){
        return ResponseEntity.status(200).body(serviceBookingService.getByPreferredTime(preferredTime));
    }

}
