package com.example.poolmaintenance.Repository;

import com.example.poolmaintenance.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {

    User findUserById(Integer id);

    @Query("select u from User u where u.email=?1")
    User giveUserByEmail(String email);

    @Query("select u from User u where u.name=?1 and u.phoneNumber=?2")
    List<User> giveListByNameAndPhoneNumber(String name,String phoneNumber);

}
