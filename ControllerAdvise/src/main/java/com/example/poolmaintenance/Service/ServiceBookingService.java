package com.example.poolmaintenance.Service;

import com.example.poolmaintenance.Api.ApiException;
import com.example.poolmaintenance.Model.CompanyPricing;
import com.example.poolmaintenance.Model.PoolDetails;
import com.example.poolmaintenance.Model.ServiceBooking;
import com.example.poolmaintenance.Repository.CompanyPricingRepository;
import com.example.poolmaintenance.Repository.PoolDetailsRepository;
import com.example.poolmaintenance.Repository.ServiceBookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceBookingService {

    private final ServiceBookingRepository serviceBookingRepository;
    private final PoolDetailsRepository poolDetailsRepository;
    private final CompanyPricingRepository companyPricingRepository;


    public List<ServiceBooking> getAllServiceBooking (){
        return serviceBookingRepository.findAll();
    }
    public void addServiceBooking(ServiceBooking serviceBooking){
        PoolDetails poolDetails = poolDetailsRepository.findPoolDetailsByUserId(serviceBooking.getUserId());
        if (poolDetails == null){
            throw new ApiException("PoolDetails not found for this user");
        }

        CompanyPricing companyPricing =companyPricingRepository.findCompanyPricingByCompanyId(serviceBooking.getCompanyId());
        if (companyPricing == null){
            throw new ApiException("Company pricing not configured");
        }

        double total = 0.0;

        double volume = poolDetails.getLength() * poolDetails.getWidth() * poolDetails.getDepth();

        if (volume <= 30) {
            total += companyPricing.getSmallPrice();
        } else if (volume <= 60) {
            total += companyPricing.getMediumPrice();
        } else {
            total += companyPricing.getLargePrice();
        }

        if ("needs cleaning".equals(poolDetails.getWaterCondition())){
            total +=companyPricing.getCleaningFee();
        }

        if ("needs filter".equals(poolDetails.getFilterStatus())){
            total += companyPricing.getFilterFee();
        }
        serviceBooking.setPrice(total);
        serviceBookingRepository.save(serviceBooking);
    }

    public void upServiceBooking(Integer id , ServiceBooking serviceBooking){
        ServiceBooking oldServiceBooking = serviceBookingRepository.findServiceBookingById(id);
        if (oldServiceBooking == null){
            throw new ApiException("ServiceBooking not found");
        }
        oldServiceBooking.setServiceDate(serviceBooking.getServiceDate());
        oldServiceBooking.setStatus(serviceBooking.getStatus());
        oldServiceBooking.setCompanyId(serviceBooking.getCompanyId());
        oldServiceBooking.setDetails(serviceBooking.getDetails());
        oldServiceBooking.setPreferredTime(serviceBooking.getPreferredTime());
        oldServiceBooking.setPaymentMethod(serviceBooking.getPaymentMethod());
        oldServiceBooking.setUserId(serviceBooking.getUserId());
        serviceBookingRepository.save(oldServiceBooking);
    }

    public void deleteServiceBooking(Integer id){
        ServiceBooking serviceBooking = serviceBookingRepository.findServiceBookingById(id);
        if (serviceBooking == null ){
            throw new ApiException("ServiceBooking not found");
        }
        serviceBookingRepository.delete(serviceBooking);
    }

    public void updateBookingStatus(Integer id,String status){
        ServiceBooking serviceBooking = serviceBookingRepository.findServiceBookingById(id);
        if (serviceBooking == null) {
            throw new ApiException("Booking not found with id: " + id);
        }
        if (status == null || status.trim().isEmpty()){
            throw new ApiException("Status must not be null or empty");
        }

        if (!status.equals("pending") && !status.equals("accepted") && !status.equals("completed") && !status.equals("cancelled")) {
            throw new ApiException("Status must be one of: pending, accepted, completed, cancelled");
        }

    serviceBooking.setStatus(status);
    serviceBookingRepository.save(serviceBooking);
    }

    public List<ServiceBooking> getUserIdAndCompanyId (Integer userId , Integer companyId){
        List<ServiceBooking> serviceBookings = serviceBookingRepository.giveByUserIdAndCompanyId(userId, companyId);
        if (serviceBookings.isEmpty()){
            throw new ApiException("userId and companyId not found");
        } return serviceBookings;
    }

    public List<ServiceBooking> getByPreferredTime(String preferredTime){
        List<ServiceBooking> serviceBookings = serviceBookingRepository.giveByListPreferredTime(preferredTime);
        if (serviceBookings.isEmpty()){
            throw new ApiException("preferredTime not found");
        }
        return serviceBookings;
    }
}
