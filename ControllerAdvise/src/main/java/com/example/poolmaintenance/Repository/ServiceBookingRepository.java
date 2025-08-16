package com.example.poolmaintenance.Repository;

import com.example.poolmaintenance.Model.ServiceBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServiceBookingRepository extends JpaRepository<ServiceBooking,Integer> {

    ServiceBooking findServiceBookingById(Integer id);

    @Query("select s from  ServiceBooking s where s.id=?1 and s.status=?2")
    ServiceBooking giveByIdAndStatus(Integer id ,String status);

    @Query("select s from ServiceBooking s where s.userId=?1 and s.companyId=?2")
    List<ServiceBooking> giveByUserIdAndCompanyId(Integer userId, Integer companyId);

    @Query("select s from ServiceBooking s where s.userId=?1 and s.companyId=?2")
    ServiceBooking giveMyBYUserIdAndCompanyId(Integer userId,Integer companyId);

    ServiceBooking findServiceBookingByUserIdAndCompanyIdAndStatus(Integer userId, Integer companyId, String status);

    @Query("select s from ServiceBooking s where s.preferredTime=?1")
    List<ServiceBooking> giveByListPreferredTime(String preferredTime);



    List<ServiceBooking> findByCompanyId(Integer companyId);

}
