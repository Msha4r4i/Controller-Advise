package com.example.poolmaintenance.Service;

import com.example.poolmaintenance.Api.ApiException;
import com.example.poolmaintenance.Model.User;
import com.example.poolmaintenance.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<User> getAllUser(){
        return userRepository.findAll();
    }

    public void addUser(User user){
        userRepository.save(user);
    }

    public void upUser(Integer id , User user){
        User oldUser = userRepository.findUserById(id);
        if (oldUser == null ){
            throw new ApiException("Id not found ");
        }
        oldUser.setCity(user.getCity());
        oldUser.setName(user.getName());
        oldUser.setEmail(user.getEmail());
        oldUser.setPhoneNumber(user.getPhoneNumber());
        userRepository.save(oldUser);
    }

    public void deleteUser(Integer id){
        User user = userRepository.findUserById(id);
        if (user == null){
            throw new ApiException("Id not found");
        }
        userRepository.delete(user);
    }

    public User getUserByEmail(String email){
        User user = userRepository.giveUserByEmail(email);
        if (user == null){
            throw new ApiException("email not found");
        }
        return user;
    }

    public List<User> getByNameAndPhoneNumber(String name, String phoneNumber){
        List<User> users = userRepository.giveListByNameAndPhoneNumber(name, phoneNumber);
        if (users.isEmpty()){
            throw new ApiException("name and phoneNumber not found");
        }
        return users;
    }

}
