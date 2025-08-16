package com.example.poolmaintenance.Controller;

import com.example.poolmaintenance.Api.ApiResponse;
import com.example.poolmaintenance.Model.User;
import com.example.poolmaintenance.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getUser(){
        return ResponseEntity.status(200).body(userService.getAllUser());
    }
    @PostMapping("/add")
    public ResponseEntity<?> addUser(@Valid @RequestBody User user ){
        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("done"));
    }
    @PutMapping("/up/{id}")
    public ResponseEntity<?> upUser(@PathVariable Integer id , @Valid @RequestBody User user){
        userService.upUser(id, user);
        return ResponseEntity.status(200).body(new ApiResponse("done"));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){
        userService.deleteUser(id);
        return ResponseEntity.status(200).body(new ApiResponse("deleted"));
    }

    @GetMapping("/get/email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email){
        return ResponseEntity.status(200).body(userService.getUserByEmail(email));
    }

    @GetMapping("/get/name/{name}/phone/{phoneNumber}")
    public ResponseEntity<?> getByNameAndPhoneNumber(@PathVariable String name, @PathVariable String phoneNumber){
        return ResponseEntity.status(200).body(userService.getByNameAndPhoneNumber(name, phoneNumber));
    }
}
